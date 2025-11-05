FROM eclipse-temurin:21-alpine
COPY ./target/workout-0.0.1-SNAPSHOT.jar /usr/src/workout/
WORKDIR /usr/src/workout
EXPOSE 8002
CMD ["java", "-jar", "workout-0.0.1-SNAPSHOT.jar"]