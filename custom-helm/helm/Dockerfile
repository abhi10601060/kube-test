FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /build
COPY . .
RUN mvn clean package -DskipTests
FROM eclipse-temurin:21-jre-alpine
WORKDIR /runtime
COPY --from=builder /build/target/*.jar service.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "service.jar"]
