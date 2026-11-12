package edu.sof309.snacky;

import java.util.regex.Pattern;

/** Java test reference for the business rules documented in docs/knowledge/business-rules.md. */
public final class SnackyRules {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private SnackyRules() { }

    public static boolean validName(String value) {
        if (value == null) return false;
        int length = value.trim().length();
        return length >= 2 && length <= 30;
    }

    public static boolean validEmail(String value) {
        if (value == null) return false;
        String email = value.trim();
        return email.length() <= 100 && EMAIL.matcher(email).matches();
    }

    public static boolean validPassword(String value) {
        return value != null && value.length() >= 6 && value.length() <= 20;
    }

    public static boolean passwordsMatch(String password, String confirmation) {
        return password != null && password.equals(confirmation);
    }

    public static boolean validProduct(String name, double price, String category) {
        return name != null && !name.trim().isEmpty() && Double.isFinite(price) && price > 0
                && ("Snack".equals(category) || "Bánh".equals(category) || "Kẹo".equals(category));
    }

    public static boolean validMessage(String value) {
        if (value == null) return false;
        int length = value.trim().length();
        return length >= 10 && length <= 500;
    }
}
