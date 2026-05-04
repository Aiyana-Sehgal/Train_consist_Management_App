import java.util.Arrays;

public class TrainConsistApp {
    public static void main(String[] args) {
        // Array of bogie type names
        String[] bogies = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        // Sort using built-in Arrays.sort()
        Arrays.sort(bogies);

        // Print sorted result
        System.out.println("Sorted Bogie Names: " + Arrays.toString(bogies));
    }
}
