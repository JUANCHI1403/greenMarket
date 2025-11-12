# Usamos la imagen oficial de Java 8 basada en Alpine
FROM eclipse-temurin:8-jdk-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el JAR compilado al contenedor
COPY target/greenmarket-mock-1.0-SNAPSHOT-jar-with-dependencies.jar mock.jar

# Exponemos el puerto de la API mock
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "mock.jar"]
