import java.util.HashMap;
import java.util.Map;

// Unmodifiable Map examples using Map.of(), Map.ofEntries(), and Map.copyOf()

class UnmodifiableMapDemo {
    public static void main(String[] args) {
        // Quick read-only map for small key-value pairs
        Map<String, Double> itemPrices = Map.of(
                "Coffee", 3.50,
                "Sandwich", 6.25,
                "Juice", 4.00
        );
        System.out.println("Menu prices: " + itemPrices);
        System.out.println("Coffee costs: $" + itemPrices.get("Coffee"));

        try {
            itemPrices.remove("Juice");
        } catch (UnsupportedOperationException ex) {
            System.out.println("Write blocked: Map.of does not allow removal.");
        }

        // Map.ofEntries works cleanly even with larger maps
        Map<Integer, String> httpStatus = Map.ofEntries(
                Map.entry(200, "OK"),
                Map.entry(201, "Created"),
                Map.entry(400, "Bad Request"),
                Map.entry(404, "Not Found")
        );
        System.out.println("HTTP codes: " + httpStatus);

        // Lock an existing HashMap into an unmodifiable map
        Map<String, String> draftConfig = new HashMap<>();
        draftConfig.put("env", "staging");
        draftConfig.put("region", "ap-south");

        Map<String, String> lockedConfig = Map.copyOf(draftConfig);
        draftConfig.put("env", "prod");

        System.out.println("Draft config: " + draftConfig);
        System.out.println("Locked config: " + lockedConfig);
    }
}
