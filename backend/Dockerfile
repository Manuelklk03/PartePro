FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN ./mvnw -q dependency:go-offline
COPY src src
# Sin pruebas: usan Testcontainers y dentro del build no hay Docker. Se ejecutan con mvnw verify y en CI.
RUN ./mvnw -q -DskipTests package

FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --no-create-home partepro
COPY --from=build /app/target/*.jar app.jar
USER partepro
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
