# Step 1: Build stage with Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom.xml first (for dependency caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the rest of the source code
COPY src ./src

# Build the app (clean + install)
RUN mvn clean install -DskipTests

# Step 2: Runtime stage with lightweight JDK
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app

# Copy only the final jar from the build stage
COPY --from=build /app/target/*.jar app.jar

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
