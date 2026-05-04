import java.util.*;
import java.util.stream.*;

public class TrainConsistApp {
    public static void main(String[] args) {
        List<String> bogies = Arrays.asList(
            "Sleeper", "AC Chair", "First Class", "General", "Luxury"
        );

        // Traditional Loop Approach
        long startLoop = System.nanoTime();
        int countLoop = 0;
        for (String b : bogies) {
            if (b.startsWith("S")) {
                countLoop++;
            }
        }
        long endLoop = System.nanoTime();
        System.out.println("Loop Count: " + countLoop);
        System.out.println("Loop Time: " + (endLoop - startLoop) + " ns");

        // Streams API Approach
        long startStream = System.nanoTime();
        long countStream = bogies.stream()
            .filter(b -> b.startsWith("S"))
            .count();
        long endStream = System.nanoTime();
        System.out.println("Stream Count: " + countStream);
        System.out.println("Stream Time: " + (endStream - startStream) + " ns");
    }
}
