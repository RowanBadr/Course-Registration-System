import java.util.regex.Pattern;

public class User {
    private String username;
    private String password;
    public User(String username, String password) {
        validatePasswordStrength(password);
        this.username = username;
        this.password = password;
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
        validatePasswordStrength(password);
        this.password = password;
    }
    private void validatePasswordStrength(String password) {
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        Pattern pattern = Pattern.compile(regex);
        if (!pattern.matcher(password).matches()) {
            throw new IllegalArgumentException("Password does not meet strength requirements");
        }
    }
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password=PROTECTED" + '}';
    }
}


