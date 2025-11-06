#builds JAR
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR  /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

#Builds Image
FROM eclipse-temurin:21-alpine
COPY --from=build /build/target/workout-0.0.1-SNAPSHOT.jar /usr/src/workout/
WORKDIR /usr/src/workout
EXPOSE 8002
CMD ["java", "-jar", "workout-0.0.1-SNAPSHOT.jar"]