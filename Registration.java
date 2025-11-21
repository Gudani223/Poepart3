public class Registration {

    private String username;
    private String password;

    public boolean registerUser(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Registration failed. Username or Password empty.");
            return false;
        }

        this.username = username;
        this.password = password;
        System.out.println("Registration successful.");
        return true;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
