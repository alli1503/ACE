FROM openjdk:21
COPY ./target/progress-0.0.1-SNAPSHOT.jar /usr/src/progress/
WORKDIR /usr/src/progress
EXPOSE 8006
CMD ["java", "-jar", "progress-0.0.1-SNAPSHOT.jar"]