FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /apigateway

COPY ./pom.xml .
RUN mvn dependency:go-offline

COPY ./src ./src

RUN mvn clean package -Dmaven.test.skip=true

FROM eclipse-temurin:21-jre-alpine AS run
WORKDIR /apigateway

COPY --from=build /apigateway/target/*.jar apigateway.jar
EXPOSE 8085
CMD ["java", "-jar", "apigateway.jar"]


