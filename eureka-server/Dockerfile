# Stage 1: Build the Java application using Maven
FROM maven:3.9.11-eclipse-temurin-25-alpine AS build
WORKDIR /app
#COPY pom.xml .
COPY . .

RUN mvn -pl eureka-server -am clean package -DskipTests

#RUN mvn clean install -DskipTests
#RUN mvn dependency:go-offline
#COPY src ./src
#RUN mvn clean install -DskipTests

# Stage 2: Create the final, smaller runtime image
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
#COPY --from=build /app/eureka-server/target/*.jar eureka-server.jar
COPY --from=build /app/eureka-server/target/*SNAPSHOT.jar app.jar

#ENTRYPOINT ["java", "-jar", "eureka-server.jar"]
ENTRYPOINT ["java", "-jar", "app.jar"]

EXPOSE 8761