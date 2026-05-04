import java.util.*;
import java.util.stream.Collectors;

class Bogie {
    String id;
    String type; // e.g., "Sleeper", "AC", "General"

    Bogie(String id, String type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public String toString() {
        return id + "(" + type + ")";
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
            new Bogie("B1", "Sleeper"),
            new Bogie("B2", "Sleeper"),
            new Bogie("B3", "AC"),
            new Bogie("B4", "General"),
            new Bogie("B5", "AC"),
            new Bogie("B6", "General")
        );

        // Group bogies by type
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
            .collect(Collectors.groupingBy(b -> b.type));

        // Print grouped bogies
        groupedBogies.forEach((type, bogieList) -> {
            System.out.println(type + " -> " + bogieList);
        });
    }
}
