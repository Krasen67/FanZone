FROM gradle:8.12.1-jdk17
WORKDIR /opt/app
COPY ./build/libs/FanZone-1.0-SNAPSHOT.jar ./

ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar FanZone-1.0-SNAPSHOT.jar"]