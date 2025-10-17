-- PostgreSQL Database Setup
-- Run this in PostgreSQL command line or pgAdmin

CREATE DATABASE app2;

-- Connect to app2 database
\c app2;

-- Create application user
CREATE USER app2_user WITH PASSWORD 'samop12';

-- Create tables
CREATE TABLE courses (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(10) NOT NULL UNIQUE,
    credits INTEGER DEFAULT 3
);

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    course_id INTEGER REFERENCES courses(id),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE enrollments (
    id SERIAL PRIMARY KEY,
    student_id INTEGER REFERENCES students(id),
    course_id INTEGER REFERENCES courses(id),
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

-- Insert default courses
INSERT INTO courses (name, code) VALUES 
('Computer Science', 'CS'),
('Mathematics', 'MATH'),
('Physics', 'PHYS'),
('Chemistry', 'CHEM');

-- Grant permissions
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO app2_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO app2_user;