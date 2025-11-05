FROM eclipse-temurin:21-alpine
COPY ./target/tracker-0.0.1-SNAPSHOT.jar /usr/src/tracker/
WORKDIR /usr/src/tracker
EXPOSE 8003
CMD ["java", "-jar", "tracker-0.0.1-SNAPSHOT.jar"]