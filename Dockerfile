# docker build -t blk-hacking-ind-bhagesh .

FROM eclipse-temurin:17-jdk
# Debian-based image chosen for wide architecture compatibility

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 5477

ENTRYPOINT ["java", "-jar", "app.jar"]