package utils;

public class SlugUtil {
    // Converts a product name to SauceDemo's id slug (e.g., "Sauce Labs Backpack" -> "sauce-labs-backpack")
    public static String toProductSlug(String productName) {
        String s = productName.trim().toLowerCase();
        // Replace non-alphanumeric with hyphen
        s = s.replaceAll("[^a-z0-9]+", "-");
        // Trim hyphens
        s = s.replaceAll("^-+|-+$", "");
        return s;
    }
}
