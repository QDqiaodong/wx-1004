ARG DOCKER_REGISTRY=

FROM ${DOCKER_REGISTRY}maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app
ENV LANG=C.UTF-8 LC_ALL=C.UTF-8

COPY pom.xml ./

RUN mkdir -p /root/.m2 && \
    echo "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\
<settings xmlns=\"http://maven.apache.org/SETTINGS/1.2.0\"\
          xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\
          xsi:schemaLocation=\"http://maven.apache.org/SETTINGS/1.2.0 https://maven.apache.org/xsd/settings-1.2.0.xsd\">\
  <mirrors>\
    <mirror>\
      <id>aliyunmaven</id>\
      <mirrorOf>central</mirrorOf>\
      <url>https://maven.aliyun.com/repository/public</url>\
    </mirror>\
  </mirrors>\
</settings>" > /root/.m2/settings.xml && \
    mvn dependency:go-offline -q

COPY src ./src

RUN mvn clean package -DskipTests -q

FROM ${DOCKER_REGISTRY}eclipse-temurin:17-jre

WORKDIR /app
ENV LANG=C.UTF-8 LC_ALL=C.UTF-8

COPY --from=builder /app/target/dormitory-locker-1.0.0.jar app.jar

EXPOSE 8118

ENTRYPOINT ["java", "-jar", "app.jar"]
