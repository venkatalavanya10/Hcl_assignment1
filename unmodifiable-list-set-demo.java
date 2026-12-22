import java.util.ArrayList;
import java.util.List;
import java.util.Set;

// Unmodifiable List and Set: List.of(), Set.of(), List.copyOf()

class UnmodifiableListSetDemo {
    public static void main(String[] args) {
        // Fixed list that cannot grow, shrink, or hold null elements
        List<String> cities = List.of("Chennai", "Pune", "Jaipur");
        System.out.println("Fixed cities: " + cities);
        System.out.println("Last city: " + cities.get(2));

        // Any write attempt throws UnsupportedOperationException
        try {
            cities.set(0, "Delhi");
        } catch (UnsupportedOperationException ex) {
            System.out.println("Write blocked: List.of cannot be changed.");
        }

        // Fixed set rejects duplicates and stays read-only
        Set<String> tags = Set.of("backend", "api", "cloud");
        System.out.println("Fixed tags: " + tags);
        System.out.println("Has 'api': " + tags.contains("api"));

        // Creating a read-only snapshot from a regular ArrayList
        List<Integer> scores = new ArrayList<>();
        scores.add(75);
        scores.add(88);
        List<Integer> frozenScores = List.copyOf(scores);
        scores.add(95);

        System.out.println("Live list: " + scores);
        System.out.println("Frozen snapshot: " + frozenScores);
    }
}
