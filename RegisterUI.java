import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class RegisterUI extends JFrame {

    private JTextField nameField, emailField;
    private JPasswordField passwordField;

    public RegisterUI() {
        setTitle("Register");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Name"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Password"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton registerBtn = new JButton("Register");
        add(registerBtn);

        registerBtn.addActionListener(e -> register());
    }

    private void register() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(name,email,password) VALUES(?,?,?)"
            );
            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());
            ps.setString(3, new String(passwordField.getPassword()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registered successfully");
            dispose();
            new LoginUI().setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Email already exists");
        }
    }
}
