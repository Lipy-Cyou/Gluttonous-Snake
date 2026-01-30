@echo off

rem Enter project directory
cd /d %~dp0

rem Compile project
call mvn clean package -DskipTests

rem Run project
java -jar target\simple-backend-0.0.1-SNAPSHOT.jar
