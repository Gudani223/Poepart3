public class Login {

    private String registeredUsername;
    private String registeredPassword;

    public Login(String username, String password) {
        this.registeredUsername = username;
        this.registeredPassword = password;
    }

    public boolean loginUser(String username, String password) {
        if (username.equals(registeredUsername) && password.equals(registeredPassword)) {
            System.out.println("Login successful.");
            return true;
        }
        System.out.println("Login failed.");
        return false;
    }
}
