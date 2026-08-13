public class User {
    private String name;
    private String phoneNumber;
    private String address;
    private String username;
    private String password;
    public User(String name, String phoneNumber, String address,
                String username, String password) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.username = username;
        this.password = password;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String toFileLine() {
        return name + "|" + phoneNumber + "|" + address + "|" + username + "|" + password;
    }
    public static User fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 5) {
            return null; // malformed line, skip
        }
        return new User(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }
    @Override
    public String toString() {
        return "Name: " + name +
               "\nPhone: " + phoneNumber +
               "\nAddress: " + address +
               "\nUsername: " + username;
    }
}