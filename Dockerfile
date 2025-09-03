Use this exact Dockerfile:

FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
#Copy the fat JAR built in the previous stage. Adjust the name if your JAR filename differs.

COPY --from=build /app/target/portfolio-backend-0.0.1-SNAPSHOT.jar /app/app.jar
#Render sets PORT; Spring Boot reads it automatically if server.port is not hardcoded

ENV PORT=8080
EXPOSE 8080
CMD ["java","-jar","/app/app.jar"]