import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.*;

public class StudentClient extends JFrame {
    private JTextField nameField, emailField, phoneField;
    private JComboBox<String> courseCombo;

    public StudentClient() {
        setupGUI();
    }

    private void setupGUI() {
        setTitle("Student Registration Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        courseCombo = new JComboBox<>(new String[]{"1", "2", "3", "4"});
        add(courseCombo, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(e -> registerStudent());
        add(registerBtn, gbc);

        pack();
        setLocationRelativeTo(null);
    }

    private void registerStudent() {
        if (!validateInputs()) return;

        try {
            URL url = new URL("http://localhost:8080/register");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

            String data = "name=" + URLEncoder.encode(nameField.getText().trim(), "UTF-8") +
                         "&email=" + URLEncoder.encode(emailField.getText().trim(), "UTF-8") +
                         "&phone=" + URLEncoder.encode(phoneField.getText().trim(), "UTF-8") +
                         "&course=" + URLEncoder.encode(courseCombo.getSelectedItem().toString(), "UTF-8");

            conn.getOutputStream().write(data.getBytes());
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String response = reader.readLine();
            reader.close();

            JOptionPane.showMessageDialog(this, response);
            if (response.contains("successfully")) {
                clearFields();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
        SwingUtilities.invokeLater(() -> new StudentClient().setVisible(true));
    }
}