FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

COPY pom.xml ./
COPY src ./src

RUN mvn -B -q -DskipTests -Dliquibase.skip=true package

FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /build/target/booking-service-1.0-SNAPSHOT.jar ./app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
