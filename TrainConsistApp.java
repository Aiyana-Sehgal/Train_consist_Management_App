
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new LinkedList<>();

        trainConsist.add(0 , "Engine");
        trainConsist.add(1 , "Sleeper");
        trainConsist.add(2 , "AC");
        trainConsist.add(3 , "Cargo");
        trainConsist.add(4 , "Guard");

        System.out.println("Initial Train Consist ");
        System.out.println(trainConsist);

        System.out.println("After Inserting 'Pamtry Car' at position 2");
        trainConsist.add(2 , "Pantry Car");

        System.out.println("After removing first and last bogie");
        trainConsist.remove(0);
        trainConsist.remove(4);
        System.out.println(trainConsist);

        System.out.println("UC4 ordered consist operations completed...");
    }
}