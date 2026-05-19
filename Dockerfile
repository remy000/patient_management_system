# Build Stage
FROM maven:3.8.5-openjdk-17 AS build

WORKDIR /app

# Copy and install dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime Stage
FROM openjdk:17.0.1-jdk-slim

WORKDIR /app

# Copy build artifact
COPY --from=build /app/target/dental_clinic_system-0.0.1-SNAPSHOT.jar .

# Expose application port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app/dental_clinic_system-0.0.1-SNAPSHOT.jar"]

# Healthcheck (Optional)
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
  CMD curl --fail http://localhost:8080/actuator/health || exit 1
