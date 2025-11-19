# Stage 1: Build the Java application using Maven
FROM maven:3.9.11-eclipse-temurin-25-alpine AS build
WORKDIR /app
COPY . .

RUN mvn -pl api-gateway -am clean package -DskipTests

# Stage 2: Create the final, smaller runtime image
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY --from=build /app/api-gateway/target/*SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 8080