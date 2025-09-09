FROM maven:3.8.5-openjdk-11 as build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:11
WORKDIR /app
COPY --from=build ./app/target/*.jar ./app.jar

ENV EUREKA_SERVER=eureka
ENV KEYCLOAK_SERVER=keycloak
ENV KEYCLOAK_PORT=8080

ENTRYPOINT java -jar app.jar