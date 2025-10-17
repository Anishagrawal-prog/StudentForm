@echo off
echo Connecting to existing app2 database...
javac -cp postgresql-jdbc.jar ConnectToApp2.java
java -cp ".;postgresql-jdbc.jar" ConnectToApp2
echo Tables created in app2 database.