FROM eclipse-temurin:21-alpine
COPY ./target/exercise-0.0.1-SNAPSHOT.jar /usr/src/exercise/
WORKDIR /usr/src/exercise
EXPOSE 8001
CMD ["java", "-jar", "exercise-0.0.1-SNAPSHOT.jar"]