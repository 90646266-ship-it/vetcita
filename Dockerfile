# Etapa 0: Obtener binarios oficiales de Maven
FROM maven:3.9-eclipse-temurin-25 AS maven-bin

# Etapa 1: Compilación y copia de dependencias con JDK 26
FROM eclipse-temurin:26-jdk AS builder
WORKDIR /app

COPY --from=maven-bin /usr/share/maven /usr/share/maven
RUN ln -s /usr/share/maven/bin/mvn /usr/local/bin/mvn

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package dependency:copy-dependencies -DskipTests -B

# Etapa 2: Ejecución ligera en JRE 26
FROM eclipse-temurin:26-jre
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
COPY --from=builder /app/target/dependency ./lib

ENTRYPOINT ["java", "-cp", "app.jar:lib/*", "pe.edu.continental.vetcita.Aplicacion"]