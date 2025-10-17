import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class StudentRegistrationForm extends JFrame {
    private JTextField nameField, emailField, phoneField;
    private JComboBox<String> courseCombo;
    private Connection connection;

    public StudentRegistrationForm() {
        initializeDatabase();
        setupGUI();
    }

    private void initializeDatabase() {
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/APP2", "postgres", "samop12");
            Statement stmt = connection.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, phone VARCHAR(15), course VARCHAR(50))");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    private void setupGUI() {
        setTitle("Student Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        add(nameField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        add(emailField, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        add(phoneField, gbc);

        // Course
        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        courseCombo = new JComboBox<>(new String[]{"Computer Science", "Mathematics", "Physics", "Chemistry"});
        add(courseCombo, gbc);

        // Register Button
        gbc.gridx = 1; gbc.gridy = 4;
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(new RegisterAction());
        add(registerBtn, gbc);

        pack();
        setLocationRelativeTo(null);
    }

    private class RegisterAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (validateInputs()) {
                saveStudent();
            }
        }
    }

    private boolean validateInputs() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty()) {
            showError("Name is required");
            return false;
        }
        if (email.isEmpty() || !email.contains("@")) {
            showError("Valid email is required");
            return false;
        }
        if (phone.isEmpty() || !phone.matches("\\d{10}")) {
            showError("Phone must be 10 digits");
            return false;
        }
        return true;
    }

    private void saveStudent() {
        try {
            PreparedStatement pstmt = connection.prepareStatement("INSERT INTO students (name, email, phone, course) VALUES (?, ?, ?, ?)");
            pstmt.setString(1, nameField.getText().trim());
            pstmt.setString(2, emailField.getText().trim());
            pstmt.setString(3, phoneField.getText().trim());
            pstmt.setString(4, courseCombo.getSelectedItem().toString());
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Student registered successfully!");
            clearFields();
        } catch (SQLException e) {
            showError("Registration failed: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseCombo.setSelectedIndex(0);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}