FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN ./mvnw -q -e -DskipTests package \
    || mvn -q -e -DskipTests package

FROM eclipse-temurin:25-jre-alpine AS final

WORKDIR /app

COPY --from=build  /app/target/Imovel-360-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
