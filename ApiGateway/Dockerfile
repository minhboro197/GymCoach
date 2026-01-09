# Use the lightweight Java 21 JRE image
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

USER root
RUN apk add --no-cache curl

# Switch back to a non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY target/ApiGateway-*.jar app.jar


EXPOSE 9000

# Recommended for Java 21 performance in containers
ENV JAVA_OPTS="-XX:+UseZGC -XX:+ZGenerational"

ENTRYPOINT ["sh", "-c", \
    "export ECS_PRIVATE_IP=$(curl -s $ECS_CONTAINER_METADATA_URI_V4 | grep -oE '[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}' | head -n 1) && \
    java $JAVA_OPTS -jar app.jar"]