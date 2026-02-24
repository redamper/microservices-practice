FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /resource-processing-service

COPY ./pom.xml .
RUN mvn dependency:go-offline

COPY ./src ./src

RUN mvn clean package -Dmaven.test.skip=true

FROM eclipse-temurin:21-jre-alpine AS run
WORKDIR /resource-service

COPY --from=build /resource-processing-service/target/*.jar resource-processing-service.jar
EXPOSE 8083
CMD ["java", "-jar", "resource-processing-service.jar"]


