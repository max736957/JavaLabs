FROM eclipse-temurin:21-jdk
WORKDIR /log
COPY HelloServer.java .
RUN javac -encoding UTF-8 HelloServer.java
EXPOSE 8080
CMD ["java", "HelloServer"]
