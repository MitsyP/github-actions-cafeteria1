FROM eclipse-temurin:21-jdk-alpine
EXPOSE 8080
ADD target/aromaysuenos.jar aromaysuenos-app.jar
ENTRYPOINT ["java", "-jar", "aromaysuenos-app.jar"]