-- STEP 1: In pgAdmin, right-click on "PostgreSQL 15" (or your version) -> Create -> Database
-- Database name: app2
-- Owner: postgres
-- Click Save

-- STEP 2: Right-click on "app2" database -> Query Tool -> Run this:

CREATE USER app2_user WITH PASSWORD 'samop12';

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

INSERT INTO courses (name, code) VALUES 
('Computer Science', 'CS'),
('Mathematics', 'MATH'),
('Physics', 'PHYS'),
('Chemistry', 'CHEM');

GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO app2_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO app2_user;