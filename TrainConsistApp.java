import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();

        System.out.println("After adding bogies: ");

        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");
        System.out.println("Passenger bogies :" + trainConsist);

        System.out.println("After Removing 'AC Chair': ");
        trainConsist.remove("AC Chair");
        System.out.println("Passenger bogies :" + trainConsist);

        System.out.println("Checking if 'Sleeper' exists: ");
        System.out.println("Contains Sleeper? : " + trainConsist.contains("Sleeper"));

        System.out.println("Final Train Passenger Consist: ");
        System.out.println(trainConsist);
        System.out.println("Train consist initialized successfully.");
    }
}