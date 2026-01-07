FROM maven:3.9.4-eclipse-temurin-21-alpine

WORKDIR /app

# Copy Maven wrapper and pom first (dependency caching)
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Download dependencies (cached layer)
RUN ./mvnw dependency:go-offline

# Copy source code
COPY src ./src

# Run Spring Boot application
CMD ["./mvnw", "spring-boot:run"]
