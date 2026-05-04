public class TrainConsistApp {
    public static void main(String[] args) {
        // Array of bogie IDs
        int[] bogieIds = {101, 102, 103, 104, 105};

        int searchId = 103; // ID to search
        boolean found = false;

        // Linear Search
        for (int id : bogieIds) {
            if (id == searchId) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("✅ Bogie ID " + searchId + " found in the train consist.");
        } else {
            System.out.println("❌ Bogie ID " + searchId + " not found.");
        }
    }
}
