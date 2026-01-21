# Use the lightweight Java 21 JRE image
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

USER root
RUN apk add --no-cache curl

# Create a non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY target/WorkoutService-*.jar app.jar

# Port 9090: gRPC traffic
# Port 8083: HTTP Health checks for Consul
EXPOSE 9092 8082

# Recommended for Java 21 performance in containers
ENV JAVA_OPTS="-XX:+UseZGC -XX:+ZGenerational"

# Fetch Private IP from ECS Metadata V4 and then start Java
ENTRYPOINT ["sh", "-c", \
    "export ECS_PRIVATE_IP=$(curl -s $ECS_CONTAINER_METADATA_URI_V4 | grep -oE '[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}' | head -n 1) && \
    java $JAVA_OPTS -jar app.jar"]