# Multi-stage build for Spring Boot application
FROM maven:3.8.8-openjdk-11 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM openjdk:11-jre-slim
ARG JAR_FILE=/app/target/leaderapp-server-0.0.1-SNAPSHOT.jar
COPY --from=build ${JAR_FILE} /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
