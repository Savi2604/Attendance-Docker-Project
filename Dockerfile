FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY AttendanceTracker.java .
RUN javac AttendanceTracker.java
CMD ["java", "AttendanceTracker"]