FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY src ./src
RUN mkdir -p out \
 && find src -name "*.java" -print0 | xargs -0 javac -d out

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/out /app/out
EXPOSE 8081
CMD ["java", "-cp", "/app/out", "App"]
