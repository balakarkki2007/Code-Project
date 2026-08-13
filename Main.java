import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrontend frontend = new LoginFrontend();
            frontend.setVisible(true);
        });
    }
}