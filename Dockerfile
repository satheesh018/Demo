FROM eclipse-temurin:17-jre
ADD /build/libs/demo-0.0.1-SNAPSHOT.jar sample.jar
CMD ["java","-jar","sample.jar"]
