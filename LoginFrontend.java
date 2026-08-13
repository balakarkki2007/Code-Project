import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
public class LoginFrontend extends JFrame {
    private final AuthBackend backend = new AuthBackend();
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);
    private final JTextField loginUsernameField = new JTextField(16);
    private final JPasswordField loginPasswordField = new JPasswordField(16);
    private final JTextField regNameField = new JTextField(16);
    private final JTextField regPhoneField = new JTextField(16);
    private final JTextArea regAddressField = new JTextArea(3, 16);
    private final JTextField regUsernameField = new JTextField(16);
    private final JPasswordField regPasswordField = new JPasswordField(16);
    public LoginFrontend() {
        super("ChandhuruMart - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 420);
        setLocationRelativeTo(null);
        setResizable(false);
        cardPanel.add(buildLoginPanel(), "LOGIN");
        cardPanel.add(buildRegisterPanel(), "REGISTER");
        add(cardPanel);

        cardLayout.show(cardPanel, "LOGIN");
    }
    private JPanel buildLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel title = new JLabel("ChandhuruMart Login", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        panel.add(loginUsernameField, gbc);
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        panel.add(loginPasswordField, gbc);
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(this::handleLogin);
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        panel.add(loginButton, gbc);
        JButton goToRegisterButton = new JButton("New user? Register here");
        goToRegisterButton.addActionListener(e -> cardLayout.show(cardPanel, "REGISTER"));
        gbc.gridy = 4;
        panel.add(goToRegisterButton, gbc);
        return panel;
    }
    private void handleLogin(ActionEvent e) {
        String username = loginUsernameField.getText().trim();
        String password = new String(loginPasswordField.getPassword());
        User user = backend.login(username, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this,
                    "Welcome back!\n\n" + user,
                    "Login Successful", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    private JPanel buildRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(regNameField, gbc);
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Phone Number:"), gbc);
        gbc.gridx = 1;
        panel.add(regPhoneField, gbc);
        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        regAddressField.setLineWrap(true);
        regAddressField.setWrapStyleWord(true);
        panel.add(new JScrollPane(regAddressField), gbc);
        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        panel.add(regUsernameField, gbc);
        gbc.gridy = 5; gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        panel.add(regPasswordField, gbc);
        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(this::handleRegister);
        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        panel.add(registerButton, gbc);
        JButton backToLoginButton = new JButton("Already have an account? Login");
        backToLoginButton.addActionListener(e -> cardLayout.show(cardPanel, "LOGIN"));
        gbc.gridy = 7;
        panel.add(backToLoginButton, gbc);
        return panel;
    }
    private void handleRegister(ActionEvent e) {
        String name = regNameField.getText();
        String phone = regPhoneField.getText().trim();
        String address = regAddressField.getText();
        String username = regUsernameField.getText();
        String password = new String(regPasswordField.getPassword());
        String result = backend.registerUser(name, phone, address, username, password);
        if (result.equals("SUCCESS")) {
            JOptionPane.showMessageDialog(this,
                    "Registration successful! You can now log in.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            clearRegisterFields();
            cardLayout.show(cardPanel, "LOGIN");
        } else {
            JOptionPane.showMessageDialog(this,
                    result, "Registration Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void clearRegisterFields() {
        regNameField.setText("");
        regPhoneField.setText("");
        regAddressField.setText("");
        regUsernameField.setText("");
        regPasswordField.setText("");
    }
}