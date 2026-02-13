FROM eclipse-temurin:17
EXPOSE 13000
ADD target/testdocker-0.0.1-SNAPSHOT.jar testdocker-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/testdocker-0.0.1-SNAPSHOT.jar"]