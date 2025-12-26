# -------- build stage --------
from gradle:8.10.2-jdk21 as build
workdir /home/gradle/project

copy gradlew gradlew
copy gradlew.bat gradlew.bat
copy gradle gradle
copy build.gradle settings.gradle ./

run chmod +x gradlew && ./gradlew dependencies --no-daemon

copy src src
run ./gradlew bootJar --no-daemon

from eclipse-temurin:21-jre
workdir /app

copy --from=build /home/gradle/project/build/libs/*.jar app.jar

expose 8080
entrypoint ["java","-jar","/app/app.jar"]
