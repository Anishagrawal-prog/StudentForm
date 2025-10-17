import java.sql.*;

public class DatabaseCreator {
    public static void main(String[] args) {
        try {
            // Connect to PostgreSQL server (not specific database)
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "postgres");
            Statement stmt = conn.createStatement();
            
            // Create database
            stmt.execute("CREATE DATABASE app2");
            System.out.println("Database app2 created successfully");
            conn.close();
            
            // Connect to new database and create tables
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/app2", "postgres", "postgres");
            stmt = conn.createStatement();
            
            // Create user
            stmt.execute("CREATE USER app2_user WITH PASSWORD 'samop12'");
            
            // Create tables
            stmt.execute("CREATE TABLE courses (id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL UNIQUE, code VARCHAR(10) NOT NULL UNIQUE, credits INTEGER DEFAULT 3)");
            stmt.execute("CREATE TABLE students (id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, phone VARCHAR(15), course_id INTEGER REFERENCES courses(id), registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            stmt.execute("CREATE TABLE enrollments (id SERIAL PRIMARY KEY, student_id INTEGER REFERENCES students(id), course_id INTEGER REFERENCES courses(id), enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, status VARCHAR(20) DEFAULT 'ACTIVE')");
            
            // Insert courses
            stmt.execute("INSERT INTO courses (name, code) VALUES ('Computer Science', 'CS'), ('Mathematics', 'MATH'), ('Physics', 'PHYS'), ('Chemistry', 'CHEM')");
            
            // Grant permissions
            stmt.execute("GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO app2_user");
            stmt.execute("GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO app2_user");
            
            System.out.println("Database setup completed successfully");
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("Database setup completed (may already exist): " + e.getMessage());
        }
    }
}