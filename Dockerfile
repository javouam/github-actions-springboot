FROM eclipse-temurin:21-jdk-alpine
EXPOSE 8080
ADD target/api-springboot.jar api-springboot.jar
ENTRYPOINT ["java", "-jar", "/api-springboot.jar"]