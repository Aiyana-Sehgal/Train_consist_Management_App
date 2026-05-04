import java.util.*;
import java.util.stream.*;

class Bogie {
    String type;   // Rectangular, Cylindrical
    String cargo;  // Coal, Petroleum, etc.

    Bogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
            new Bogie("Rectangular", "Coal"),
            new Bogie("Cylindrical", "Petroleum"),
            new Bogie("Rectangular", "Grain"),
            new Bogie("Cylindrical", "Petroleum")
        );

        // Safety rule: Cylindrical bogies must carry Petroleum
        boolean isSafe = bogies.stream()
            .allMatch(b -> {
                if (b.type.equalsIgnoreCase("Cylindrical")) {
                    return b.cargo.equalsIgnoreCase("Petroleum");
                }
                return true; // Non-cylindrical bogies can carry anything
            });

        if (isSafe) {
            System.out.println("✅ Train is SAFE and compliant.");
        } else {
            System.out.println("❌ Train is NOT safe. Safety rules violated.");
        }
    }
}
