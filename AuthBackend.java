import java.io.*;
import java.util.*;
public class AuthBackend {
    private static final String DATA_FILE = "users.txt";
    private final Map<String, User> usersByUsername = new LinkedHashMap<>();
    public AuthBackend() {
        loadUsersFromFile();
    }
        private void loadUsersFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return; // first run, no data yet
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                User user = User.fromFileLine(line);
                if (user != null) {
                    usersByUsername.put(user.getUsername(), user);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
    }
    private void appendUserToFile(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE, true))) {
            writer.write(user.toFileLine());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving user: " + e.getMessage());
        }
    }
    public String registerUser(String name, String phoneNumber, String address,
                                String username, String password) {
        if (name == null || name.trim().isEmpty()) {
            return "Name cannot be empty.";
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            return "Phone number must be exactly 10 digits.";
        }
        if (address == null || address.trim().isEmpty()) {
            return "Address cannot be empty.";
        }
        if (username == null || username.trim().isEmpty()) {
            return "Username cannot be empty.";
        }
        if (password == null || password.length() < 4) {
            return "Password must be at least 4 characters.";
        }
        if (usersByUsername.containsKey(username)) {
            return "Username already exists. Please choose another.";
        }
        User newUser = new User(name.trim(), phoneNumber.trim(), address.trim(),
                                 username.trim(), password);
        usersByUsername.put(username, newUser);
        appendUserToFile(newUser);
        return "SUCCESS";
    }
    public User login(String username, String password) {
        User user = usersByUsername.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    public boolean usernameExists(String username) {
        return usersByUsername.containsKey(username);
    }
}