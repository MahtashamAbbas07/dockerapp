FROM openjdk:17

WORKDIR /usr/app/

COPY target/dockerapp.jar /usr/app/

EXPOSE 9095

ENTRYPOINT "java -jar dockerapp.jar"