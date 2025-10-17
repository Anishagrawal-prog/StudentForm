import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.concurrent.Executors;

public class StudentServer {
    private Connection connection;

    public StudentServer() {
        initializeDatabase();
        startServer();
    }

    private void initializeDatabase() {
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/APP2", "postgres", "samop12");
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    private void startServer() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/register", new RegisterHandler());
            server.createContext("/", new StaticHandler());
            server.setExecutor(Executors.newFixedThreadPool(4));
            server.start();
            System.out.println("Server started on http://localhost:8080");
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    class RegisterHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                String[] params = body.split("&");
                String name = "", email = "", phone = "", course = "";
                
                for (String param : params) {
                    String[] kv = param.split("=");
                    if (kv.length == 2) {
                        String key = URLDecoder.decode(kv[0], "UTF-8");
                        String value = URLDecoder.decode(kv[1], "UTF-8");
                        switch (key) {
                            case "name": name = value; break;
                            case "email": email = value; break;
                            case "phone": phone = value; break;
                            case "course": course = value; break;
                        }
                    }
                }

                String response = registerStudent(name, email, phone, course);
                exchange.getResponseHeaders().set("Content-Type", "text/plain");
                exchange.sendResponseHeaders(200, response.length());
                exchange.getResponseBody().write(response.getBytes());
                exchange.close();
            }
        }
    }

    class StaticHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String html = """
                <!DOCTYPE html>
                <html>
                <head><title>Student Registration</title></head>
                <body>
                <h2>Student Registration Form</h2>
                <form action="/register" method="post">
                    <p>Name: <input type="text" name="name" required></p>
                    <p>Email: <input type="email" name="email" required></p>
                    <p>Phone: <input type="text" name="phone" pattern="\\d{10}" required></p>
                    <p>Course: 
                        <select name="course">
                            <option value="1">Computer Science</option>
                            <option value="2">Mathematics</option>
                            <option value="3">Physics</option>
                            <option value="4">Chemistry</option>
                        </select>
                    </p>
                    <p><input type="submit" value="Register"></p>
                </form>
                </body>
                </html>
                """;
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, html.length());
            exchange.getResponseBody().write(html.getBytes());
            exchange.close();
        }
    }

    private String registerStudent(String name, String email, String phone, String course) {
        if (name.isEmpty() || email.isEmpty() || !email.contains("@") || !phone.matches("\\d{10}")) {
            return "Invalid input data";
        }

        try {
            PreparedStatement pstmt = connection.prepareStatement("INSERT INTO students (name, email, phone, course_id) VALUES (?, ?, ?, ?)");
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setInt(4, Integer.parseInt(course));
            pstmt.executeUpdate();
            return "Student registered successfully!";
        } catch (SQLException e) {
            return "Registration failed: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        new StudentServer();
    }
}