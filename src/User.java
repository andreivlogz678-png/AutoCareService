import java.util.Objects;

public class User {
    private String name;
    private String phone;
    private String username;
    private String password;
    private String email;

    public User(String name, String phone, String username, String password, String email) {
        this.name = name;
        this.phone = phone;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void viewAccount() {
        System.out.println("My account: " + username);
    }

    public void identify() {
        System.out.println("I am a generic user.");
    }

    public void display() {
        System.out.println("----- USER -----");
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
    }

    @Override
    public String toString() {
        return String.format("User: %s | Phone: %s | Username: %s | Email: %s", name, phone, username, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(name, user.name) &&
                Objects.equals(phone, user.phone) &&
                Objects.equals(username, user.username) &&
                Objects.equals(password, user.password) &&
                Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phone, username, password, email);
    }
}
