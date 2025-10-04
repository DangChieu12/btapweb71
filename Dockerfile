# Stage 1: Build
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run Tomcat
FROM tomcat:10.1-jdk17
WORKDIR /usr/local/tomcat/webapps/

# Copy WAR ra tên ROOT.war để deploy mặc định tại "/"
COPY --from=build /app/target/bai9_cart-1.0-SNAPSHOT.war ./ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]

