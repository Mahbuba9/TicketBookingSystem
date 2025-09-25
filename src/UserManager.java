import java.util.ArrayList;

// Manage user registration and lookup
public class UserManager {
    private ArrayList<User> users;

    public UserManager() {
        users = new ArrayList<>();
    }

    // Register a user
    public void registerUser(User user) {
        users.add(user);
        System.out.println("User registered: " + user.getName());
    }

    // List registered users
    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered yet.");
        } else {
            System.out.println("\nRegistered Users:");
            for (User u : users) {
                u.displayUserInfo();
            }
        }
    }

    // Find user by ID
    public User findUserById(int id) {
        for (User u : users) {
            if (u.getUserId() == id) return u;
        }
        return null;
    }
}
