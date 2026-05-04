// Custom Exception Class
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// Bogie Class
class Bogie {
    String type;
    int capacity;

    Bogie(String type, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException(
                "Capacity must be positive for bogie type: " + type
            );
        }
        this.type = type;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return type + " Bogie with capacity " + capacity;
    }
}

// Main Application
public class TrainConsistApp {
    public static void main(String[] args) {
        try {
            Bogie b1 = new Bogie("Sleeper", 72);
            System.out.println(b1);

            Bogie b2 = new Bogie("AC Chair", 0); // Invalid capacity
            System.out.println(b2);

        } catch (InvalidCapacityException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
