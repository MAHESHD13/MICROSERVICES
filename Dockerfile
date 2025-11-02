# Use JDK 21 base image
FROM openjdk:21-jdk-slim

# Set working directory
WORKDIR /app

# Copy the actual JAR name
COPY target/billing-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the application port
EXPOSE 4001
EXPOSE 9001

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
