#builds JAR
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR  /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

#Builds Image
FROM eclipse-temurin:21-alpine
COPY --from=build /build/target/exercise-0.0.1-SNAPSHOT.jar /usr/src/exercise/
WORKDIR /usr/src/exercise
EXPOSE 8001
CMD ["java", "-jar", "exercise-0.0.1-SNAPSHOT.jar"]