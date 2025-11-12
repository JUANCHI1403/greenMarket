package com.greenmarket.mock;

import static spark.Spark.*;
import com.google.gson.Gson;
import java.util.*;

public class MockApiServer {
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        port(8080);
        System.out.println("🚀 Mock API GreenMarket ejecutándose en http://localhost:8080");

        post("/auth/login", (req, res) -> {
            Map<String, String> credentials = gson.fromJson(req.body(), Map.class);
            res.type("application/json");
            if ("admin@green.com".equals(credentials.get("email")) &&
                "adminpass".equals(credentials.get("password"))) {
                return gson.toJson(Collections.singletonMap("token", "fake-jwt-token"));
            } else {
                res.status(401);
                return gson.toJson(Collections.singletonMap("error", "Credenciales inválidas"));
            }
        });

        get("/products", (req, res) -> {
            res.type("application/json");
            List<Map<String, Object>> products = new ArrayList<>();
            products.add(new HashMap<String, Object>() {{
                put("id", 1);
                put("name", "Manzanas Orgánicas");
                put("price", 1.25);
            }});
            products.add(new HashMap<String, Object>() {{
                put("id", 2);
                put("name", "Peras Verdes");
                put("price", 1.10);
            }});
            products.add(new HashMap<String, Object>() {{
                put("id", 3);
                put("name", "Lechuga Hidropónica");
                put("price", 0.85);
            }});
            return gson.toJson(products);
        });

        get("/products/:id", (req, res) -> {
            int id = Integer.parseInt(req.params(":id"));
            res.type("application/json");
            return gson.toJson(Collections.singletonMap("product",
                    new HashMap<String, Object>() {{
                        put("id", id);
                        put("name", "Producto #" + id);
                        put("price", Math.random() * 5 + 1);
                    }}
            ));
        });
    }
}
