

import java.util.Set;

public class User {
    private String id;
    private String userName;
    private String passwords;
    private String email;
    private Set<String> roles;

    private static final Set<String> VALID_ROLES = Set.of("USER", "ADMIN", "SUBSCRIBER");

    public User(String id, String userName, String passwords, String email, Set<String> roles) {
        setId(id);
        setUserName(userName);
        setPassword(passwords);
        setEmail(email);
        setRoles(roles);
    }

    public void setId(String id) {
        if (id == null || !id.startsWith("ISTAD-")) {
            throw new UserValidateException("ID must start with 'ISTAD-'");
        }
        this.id = id;
    }

    public void setUserName(String userName) {
        if (userName == null || !userName.matches("^[a-zA-Z_]{5,}$")) {
            throw new UserValidateException("Username must be 5 characters up (letters and underscores only)");
        }
        this.userName = userName;
    }

    public void setPassword(String password) {
        String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        if (password == null || !password.matches(passwordPattern)) {
            throw new UserValidateException("Password must be 8 characters up with Upper, Lower, and Special character.");
        }
        this.passwords = password;
    }

    public void setEmail(String email) {
        String emailPattern = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (email == null || !email.matches(emailPattern)) {
            throw new UserValidateException("Invalid email format.");
        }
        this.email = email;
    }

    public void setRoles(Set<String> roles) {
        if (roles == null || roles.isEmpty()) {
            throw new UserValidateException("User must have at least one role.");
        }
        for (String r : roles) {
            if (!VALID_ROLES.contains(r.toUpperCase())) {
                throw new UserValidateException("Invalid role: " + r + ". Allowed: " + VALID_ROLES);
            }
        }
        this.roles = roles;
    }

    @Override
    public String toString() {
        return "User Details: [ID=" + id + ", User=" + userName + ", Email=" + email + ", Roles=" + roles + "]";
    }
}
