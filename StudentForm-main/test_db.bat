@echo off
echo Testing database connection...
javac -cp postgresql-jdbc.jar TestConnection.java
java -cp ".;postgresql-jdbc.jar" TestConnection