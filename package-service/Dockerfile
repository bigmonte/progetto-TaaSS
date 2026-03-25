# ===== STAGE 1: BUILD =====
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copio il pom per sfruttare la cache
COPY pom.xml .
RUN mvn -q dependency:go-offline

# Copio il codice sorgente
COPY src ./src

# Compilo il progetto
RUN mvn -q clean package -DskipTests


# ===== STAGE 2: RUNTIME =====
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app

# Copio il jar generato
COPY --from=build /app/target/*.jar app.jar

# Espongo la porta del microservizio
EXPOSE 8083

# Avvio dell'app
ENTRYPOINT ["java", "-jar", "app.jar"]
