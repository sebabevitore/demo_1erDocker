FROM eclipse-temurin:17-jdk-jammy
ARG JAR_FILE=target/estudianteprogramacion-0.0.1.jar
COPY ${JAR_FILE} app_estudiante.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app_estudiante.jar"]