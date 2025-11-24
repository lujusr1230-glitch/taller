FROM openjdk:17
COPY "./target/ProyectoSwingMySQL-1.0-SNAPSHOT.jar" "app.jar"
EXPOSE 3306
ENTRYPOINT [ "java", "-jar", "app.jar" ]
