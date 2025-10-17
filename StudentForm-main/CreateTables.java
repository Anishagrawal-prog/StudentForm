import java.sql.*;

public class CreateTables {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/APP2", "postgres", "samop12");
            Statement stmt = conn.createStatement();
            
            stmt.execute("CREATE TABLE IF NOT EXISTS courses (id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL UNIQUE, code VARCHAR(10) NOT NULL UNIQUE, credits INTEGER DEFAULT 3)");
            
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, phone VARCHAR(15), course_id INTEGER REFERENCES courses(id), registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            
            stmt.execute("CREATE TABLE IF NOT EXISTS enrollments (id SERIAL PRIMARY KEY, student_id INTEGER REFERENCES students(id), course_id INTEGER REFERENCES courses(id), enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, status VARCHAR(20) DEFAULT 'ACTIVE')");
            
            stmt.execute("INSERT INTO courses (name, code) VALUES ('Computer Science', 'CS'), ('Mathematics', 'MATH'), ('Physics', 'PHYS'), ('Chemistry', 'CHEM') ON CONFLICT DO NOTHING");
            
            System.out.println("Tables created successfully in APP2 database");
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}