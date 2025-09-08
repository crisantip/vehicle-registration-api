FROM eclipse-temurin:24
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
CMD ls -l
EXPOSE 8282
ENTRYPOINT ["java", "-jar", "app.jar"]