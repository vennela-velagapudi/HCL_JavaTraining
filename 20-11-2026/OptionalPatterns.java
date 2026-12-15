import java.util.*;

public class OptionalPatternsDemo {
    static Optional<String> findUserEmail(String username) {
        Map<String, String> directory = Map.of(
            "ravi", "ravi@hcl.example.com",
            "sneha", "sneha@hcl.example.com"
        );
        return Optional.ofNullable(directory.get(username));
    }

    public static void main(String[] args) {
        String raviDomain = findUserEmail("ravi")
            .map(email -> email.substring(email.indexOf('@') + 1))
            .orElse("unknown-domain");
        System.out.println("Ravi domain: " + raviDomain);

        String guestEmail = findUserEmail("unknown")
            .orElseGet(() -> "guest@hcl.example.com");
        System.out.println("Guest fallback: " + guestEmail);

        findUserEmail("sneha").ifPresentOrElse(
            email -> System.out.println("Sending alert to: " + email),
            () -> System.out.println("No email registered")
        );

        try {
            String missing = findUserEmail("admin")
                .filter(e -> e.endsWith(".com"))
                .orElseThrow(() -> new IllegalStateException("Admin email missing"));
            System.out.println(missing);
        } catch (IllegalStateException ex) {
            System.out.println("Handled safely: " + ex.getMessage());
        }
    }
}