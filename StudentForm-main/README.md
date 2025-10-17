# Student Registration System

Java Swing-based application for student registration with PostgreSQL database.

## Features
- Swing GUI for student data entry
- Input validation (name, email, phone)
- PostgreSQL database integration
- Client-server architecture option

## Setup
1. Create PostgreSQL database named "APP2"
2. Run: `java -cp ".;postgresql-jdbc.jar" CreateTables`
3. Run: `java -cp ".;postgresql-jdbc.jar" StudentRegistrationForm`

## Files
- `StudentRegistrationForm.java` - Main Swing application
- `StudentServer.java` - HTTP server with web interface
- `StudentClient.java` - Client application
- `CreateTables.java` - Database setup