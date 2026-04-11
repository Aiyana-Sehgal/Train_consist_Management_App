
import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        Set<String> trainConsist = new LinkedHashSet<>();

        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Final Train Formation ");
        System.out.println(trainConsist);

        System.out.println("UC5 formation setup completed...");
    }
}