FROM openjdk:26-ea-jdk

COPY target/SimpleDocker.jar app.jar

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "/app.jar" ]