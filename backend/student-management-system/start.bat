@echo off

rem 进入项目目录
cd /d %~dp0

rem 编译项目
call mvn clean package -DskipTests

rem 运行项目
java -jar target\student-management-system-0.0.1-SNAPSHOT.jar
