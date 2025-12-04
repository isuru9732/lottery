FROM maven:3.6.3-openjdk-17 AS build_step

RUN mkdir -p /root/.m2 \
    && mkdir /root/.m2/repository

WORKDIR /app

COPY . .

RUN cp ./lottery-all/src/main/resources/application.properties.example ./lottery-all/src/main/resources/application.properties

RUN mvn clean install

FROM container-registry.oracle.com/java/openjdk:17

WORKDIR /app

COPY --from=build_step app/lottery-all/target/*.jar /app/app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]