# En este archivo se iran detallando los pasos para lograr la etapa de CI


#### **Dockerfile**
- FROM eclipse-temurin:21-jdk-alpine
- EXPOSE 8080
- ADD target/api-springboot.jar api-springboot.jar
- ENTRYPOINT ["java", "-jar", "/api-springboot.jar"]


#### **Work flow**
Los work flow se configuran en git/fithub en la sección de los **Actions**, en esta sección, seleccionar el tipo de Action que se requiere ejecutar, este ejemplo se va a trabajar con **Java white**

Al realizar el commit, se debe generar una carpeta en la raiz del proyecto (maven.yml - contiene el flujo de trabajo) 




#### **docker image**
Se requiere generar una imagen en docker, ir a la ruta: **https://hub.docker.com/**