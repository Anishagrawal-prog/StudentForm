@echo off
echo Downloading PostgreSQL JDBC driver...
curl -o postgresql-jdbc.jar https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.1/postgresql-42.7.1.jar

echo Compiling...
javac -cp postgresql-jdbc.jar CreateTables.java

echo Creating tables in APP2 database...
java -cp ".;postgresql-jdbc.jar" CreateTables

pause