import java.util.Arrays;

public class TrainConsistApp {
    public static void main(String[] args) {
        // Sorted array of bogie IDs
        String[] bogieIds = {"101", "102", "103", "104", "105"};

        String searchKey = "103"; // Bogie ID to search

        int low = 0;
        int high = bogieIds.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;
            int comparison = searchKey.compareTo(bogieIds[mid]);

            if (comparison == 0) {
                System.out.println("✅ Bogie ID " + searchKey + " found at index " + mid);
                found = true;
                break;
            } else if (comparison < 0) {
                high = mid - 1; // Search left half
            } else {
                low = mid + 1; // Search right half
            }
        }

        if (!found) {
            System.out.println("❌ Bogie ID " + searchKey + " not found.");
        }
    }
}
