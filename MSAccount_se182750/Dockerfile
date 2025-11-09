FROM eclipse-temurin:17-jdk


WORKDIR /app

COPY target/MSAccount_se182750-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]