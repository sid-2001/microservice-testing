# Multi-stage Dockerfile keeps the final Java image small and production-like.

# Build stage: compiles the Spring Boot jar with Maven.
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B clean package -DskipTests

# Runtime stage: runs only the compiled jar on a lightweight JRE image.
FROM eclipse-temurin:17-jre
WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/* \
    && useradd --system --create-home --shell /usr/sbin/nologin warehouse
COPY --from=build /workspace/target/warehouse-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
USER warehouse
ENTRYPOINT ["java", "-jar", "app.jar"]
