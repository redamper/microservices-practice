FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /eureka-server

COPY ./pom.xml .
RUN mvn dependency:go-offline

COPY ./src ./src

RUN mvn clean package -Dmaven.test.skip=true

FROM eclipse-temurin:21-jre-alpine AS run
WORKDIR /eureka-server

COPY --from=build /eureka-server/target/*.jar eureka-server.jar
# application.yaml configures server.port=8761
EXPOSE 8761
CMD ["java", "-jar", "eureka-server.jar"]


