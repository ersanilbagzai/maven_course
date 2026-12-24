FROM maven:3.10.3-eclipse-temurin-21 AS build
WORKDIR /build
COPY . .
RUN --mount=type=cache,target=/root/.m2 mvn -B -pl tasktrack-api -am package

FROM eclipse-temurin:21.0.13.1_2-jre
WORKDIR /app
COPY --from=build /build/tasktrack-api/target/tasktrack-api-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
