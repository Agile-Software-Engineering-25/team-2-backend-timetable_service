# =============================
# Multi-Stage Docker Build für Spring Boot Backend
# =============================

# Maven Wrapper
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Java
FROM gcr.io/distroless/java21-debian12:nonroot AS production
WORKDIR /app

# copy built JAR
COPY --from=builder /app/target/*.jar /app/app.jar

# Env vars & Port config
ENV PORT=8080 \
        DB_URL=jdbc:postgresql://localhost:5432/db
EXPOSE ${PORT}

# Healthcheck
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:${PORT}/actuator/health || exit 1

# Start Spring Boot
ENTRYPOINT ["/usr/bin/java", "-jar", "/app/app.jar"]
