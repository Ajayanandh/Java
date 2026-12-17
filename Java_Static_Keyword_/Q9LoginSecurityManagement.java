class UserAccount {
    private String username;
    private int loginAttempts;
    private boolean locked;
    private static final int MAX_ATTEMPTS = 3;
    static { System.out.println("Login security policy loaded. Maximum attempts: " + MAX_ATTEMPTS); }
    UserAccount(String username) { this.username = username; }
    boolean login(String password, String correctPassword) {
        if (!isEligibleForLogin(this)) {
            System.out.println(username + ": Account is locked."); return false;
        }
        if (password.equals(correctPassword)) {
            loginAttempts = 0; System.out.println(username + ": Login successful."); return true;
        }
        loginAttempts++;
        System.out.println(username + ": Incorrect password. Attempts: " + loginAttempts);
        if (loginAttempts >= MAX_ATTEMPTS) {
            locked = true; System.out.println(username + ": Account locked.");
        }
        return false;
    }
    static boolean isEligibleForLogin(UserAccount user) {
        return user != null && !user.locked && user.loginAttempts < MAX_ATTEMPTS;
    }
    void displayStatus() {
        System.out.println(username + " | Attempts: " + loginAttempts + " | Locked: " + locked);
    }
}
public class Q9LoginSecurityManagement {
    public static void main(String[] args) {
        UserAccount alice = new UserAccount("alice");
        UserAccount bob = new UserAccount("bob");
        UserAccount charlie = new UserAccount("charlie");
        System.out.println("\nAlice: successful login"); alice.login("alice123", "alice123");
        System.out.println("\nBob: wrong then correct password");
        bob.login("wrong", "bob123"); bob.login("bob123", "bob123");
        System.out.println("\nCharlie: three wrong passwords, then another attempt");
        charlie.login("wrong1", "charlie123");
        charlie.login("wrong2", "charlie123");
        charlie.login("wrong3", "charlie123");
        charlie.login("charlie123", "charlie123");
        alice.displayStatus(); bob.displayStatus(); charlie.displayStatus();
        System.out.println("Can Charlie try again? " + UserAccount.isEligibleForLogin(charlie));
    }
}
