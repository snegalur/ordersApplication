# Use lightweight OpenJDK 21
FROM eclipse-temurin:21-jdk-alpine
# Set working directory
WORKDIR /app
# Copy Spring Boot fat jar (ensure path matches your Gradle output)
COPY build/libs/ordersApplication-0.0.1-SNAPSHOT.jar app.jar
# Expose port
EXPOSE 8080
# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
