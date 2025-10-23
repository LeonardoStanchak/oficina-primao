# Dockerfile (raiz do repo)
FROM eclipse-temurin:17-jre
WORKDIR /opt/app
ARG JAR_FILE=target/*-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar

# boas flags de runtime
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75.0 -Dfile.encoding=UTF-8"

EXPOSE 8080
ENTRYPOINT ["java","-jar","/opt/app/app.jar"]
