import java.util.List;
import java.util.stream.Collectors;

// Modern String API methods added in Java 11 through Java 15

class JavaStringNewMethods {
    public static void main(String[] args) {
        // isBlank returns true for empty strings or whitespace-only text
        String input = "   \n\t  ";
        System.out.println("isEmpty check: " + input.isEmpty());
        System.out.println("isBlank check: " + input.isBlank());

        // strip variants trim leading/trailing spaces safely
        String title = "   Backend Track   ";
        System.out.println("strip: [" + title.strip() + "]");
        System.out.println("stripLeading: [" + title.stripLeading() + "]");
        System.out.println("stripTrailing: [" + title.stripTrailing() + "]");

        // repeat builds repeated text easily
        System.out.println("Divider: " + "-".repeat(12));

        // lines turns multi-line string into a stream of individual lines
        String notes = "Arrays\nStreams\nRecords";
        List<String> topics = notes.lines().collect(Collectors.toList());
        System.out.println("Parsed lines: " + topics);

        // indent shifts every line by given spaces
        System.out.print("Indented block:\n" + "Item A\nItem B".indent(3));

        // formatted inserts arguments cleanly into a template string
        String summary = "Order #%d total is $%.2f".formatted(405, 89.50);
        System.out.println("Formatted text: " + summary);
    }
}
