#builds JAR
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR  /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

#Builds Image
FROM eclipse-temurin:21-alpine
COPY --from=build /build/target/tracker-0.0.1-SNAPSHOT.jar /usr/src/tracker/
WORKDIR /usr/src/tracker
EXPOSE 8003
CMD ["java", "-jar", "tracker-0.0.1-SNAPSHOT.jar"]