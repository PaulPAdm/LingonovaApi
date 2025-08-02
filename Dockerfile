FROM mcr.microsoft.com/openjdk/jdk:21-ubuntu
LABEL authors="Pavel Popov"

WORKDIR /app
COPY target/Lingonova-0.0.1-SNAPSHOT.jar app.jar
RUN mkdir -p /app/images
ENTRYPOINT ["java", "-jar", "app.jar"]
