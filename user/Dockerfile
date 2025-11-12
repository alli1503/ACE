#builds JAR
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR  /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

#Builds Image
FROM eclipse-temurin:21-alpine
COPY --from=build /build/target/user-0.0.1-SNAPSHOT.jar /usr/src/user/
WORKDIR /usr/src/user
EXPOSE 8010
CMD ["java", "-jar", "user-0.0.1-SNAPSHOT.jar"]