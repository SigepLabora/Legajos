FROM maven:3.9.5-eclipse-temurin-21 AS build

WORKDIR /app

COPY /libs ./libs
RUN mvn install:install-file -Dfile=./libs/ojdbc17.jar -DgroupId=com.oracle.database.jdbc -DartifactId=ojdbc17 -Dversion=21.10.0.0 -Dpackaging=jar

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY /src ./src
RUN mvn clean package -DskipTests
#------------------------------------------------
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]