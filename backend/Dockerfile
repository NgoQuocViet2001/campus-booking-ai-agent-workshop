# syntax=docker/dockerfile:1.7

FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY backend/.mvn /app/backend/.mvn
COPY backend/mvnw /app/backend/mvnw
COPY backend/pom.xml /app/backend/pom.xml

RUN chmod +x /app/backend/mvnw
RUN --mount=type=cache,target=/root/.m2 \
    cd /app/backend && ./mvnw -q -DskipTests dependency:go-offline

COPY backend/src /app/backend/src

RUN --mount=type=cache,target=/root/.m2 \
    cd /app/backend && ./mvnw -q -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app/backend

COPY --from=build /app/backend/target/backend-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
