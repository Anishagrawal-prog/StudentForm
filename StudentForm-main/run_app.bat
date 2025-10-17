@echo off
echo Setting up and running Student Registration Application...

echo Step 1: Creating database tables...
javac -cp postgresql-jdbc.jar CreateTables.java
java -cp ".;postgresql-jdbc.jar" CreateTables

echo Step 2: Compiling and running Swing application...
javac -cp postgresql-jdbc.jar StudentRegistrationForm.java
java -cp ".;postgresql-jdbc.jar" StudentRegistrationForm