class PassengerBogie {
    String type;
    int capacity;

    PassengerBogie(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return type + " (" + capacity + ")";
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {
        PassengerBogie[] bogies = {
            new PassengerBogie("Sleeper", 72),
            new PassengerBogie("AC Chair", 54),
            new PassengerBogie("First Class", 36),
            new PassengerBogie("General", 90)
        };

        // Bubble Sort by capacity
        for (int i = 0; i < bogies.length - 1; i++) {
            for (int j = 0; j < bogies.length - i - 1; j++) {
                if (bogies[j].capacity > bogies[j + 1].capacity) {
                    PassengerBogie temp = bogies[j];
                    bogies[j] = bogies[j + 1];
                    bogies[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Passenger Bogies by Capacity:");
        for (PassengerBogie b : bogies) {
            System.out.println(b);
        }
    }
}
