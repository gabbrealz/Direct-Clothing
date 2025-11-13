FROM maven:3.9.9-eclipse-temurin-23-alpine AS build
WORKDIR /build
COPY project/pom.xml .
RUN mvn dependency:go-offline
COPY project/src src/
RUN mvn clean package

FROM eclipse-temurin:23-jre-alpine
ARG JAR_NAME=directclothing-1.0.0
COPY --from=build /build/target/${JAR_NAME}.jar /final/directclothing.jar
EXPOSE 8080
ENTRYPOINT [ "java", "-jar", "/final/directclothing.jar" ]