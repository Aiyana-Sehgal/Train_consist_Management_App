import java.util.*;
import java.util.stream.*;

class Bogie {
    String id;
    String type;   // e.g., "Sleeper", "AC", "General"
    int capacity;  // number of seats

    Bogie(String id, String type, int capacity) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return id + "(" + type + ", " + capacity + ")";
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
            new Bogie("B1", "Sleeper", 72),
            new Bogie("B2", "Sleeper", 72),
            new Bogie("B3", "AC", 54),
            new Bogie("B4", "General", 90),
            new Bogie("B5", "AC", 54),
            new Bogie("B6", "General", 90)
        );

        // UC10: Count total seats using reduce
        int totalSeats = bogies.stream()
            .map(b -> b.capacity)          // extract seat capacity
            .reduce(0, Integer::sum);      // sum them up

        System.out.println("Total seating capacity: " + totalSeats);
    }
}
