class WeakPasswordException extends Exception {
    public WeakPasswordException(String message) {
        super(message);
    }
}

public class WeakPasswordExceptionDemo {
    public static void validatePassword(String password) throws WeakPasswordException {
        if (password.length() < 8) {
            throw new WeakPasswordException("Password must be at least 8 characters long.");
        }
        if (!password.matches(".*\\d.*")) {
            throw new WeakPasswordException("Password must contain at least one digit.");
        }
        if (!password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
            throw new WeakPasswordException("Password must contain at least one special character.");
        }
        System.out.println("Password is strong enough.");
    }

    public static void main(String[] args) {
        String password = "Password123!";
        try {
            validatePassword(password);
        } catch (WeakPasswordException e) {
            System.out.println("Weak Password: " + e.getMessage());
        }
    }
}
