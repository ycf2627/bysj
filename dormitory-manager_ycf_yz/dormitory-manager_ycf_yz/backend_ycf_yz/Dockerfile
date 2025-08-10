FROM openjdk:8-jdk-alpine

WORKDIR /app

COPY target/dormitory-manager-backend.war /app/app.war

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.war", "--spring.profiles.active=prod"] 