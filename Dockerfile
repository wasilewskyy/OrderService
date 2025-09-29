FROM openjdk:21
MAINTAINER jw
COPY target/order-service-0.0.1-SNAPSHOT.jar order-service-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "/order-service-0.0.1-SNAPSHOT.jar"]