@echo off
echo Downloading PostgreSQL JDBC driver...
curl -o postgresql-jdbc.jar https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.1/postgresql-42.7.1.jar

echo Compiling database creator...
javac -cp postgresql-jdbc.jar DatabaseCreator.java

echo Creating database and tables...
java -cp ".;postgresql-jdbc.jar" DatabaseCreator

echo Database setup complete. Check pgAdmin and refresh.