import java.util.*;

public class TrainConsistApp {
    public static void main(String[] args) {
        // Example: empty bogie list
        List<String> bogieIds = new ArrayList<>();

        String searchKey = "103";

        // Defensive check before search
        if (bogieIds.isEmpty()) {
            throw new IllegalStateException(
                "❌ Cannot perform search: Train has no bogies."
            );
        }

        // Linear search (or binary search if sorted)
        boolean found = false;
        for (String id : bogieIds) {
            if (id.equals(searchKey)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("✅ Bogie ID " + searchKey + " found.");
        } else {
            System.out.println("❌ Bogie ID " + searchKey + " not found.");
        }
    }
}
