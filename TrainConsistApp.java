// Custom Runtime Exception
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Goods Bogie Class
class GoodsBogie {
    String shape;
    String cargo;

    public GoodsBogie(String shape) {
        this.shape = shape;
    }

    public void assignCargo(String cargo) {
        try {
            // Safety rule: Rectangular bogies cannot carry Petroleum
            if (shape.equalsIgnoreCase("Rectangular") && cargo.equalsIgnoreCase("Petroleum")) {
                throw new CargoSafetyException("Unsafe assignment: Petroleum cannot be carried in a Rectangular bogie!");
            }
            this.cargo = cargo;
            System.out.println("✅ Cargo assigned successfully: " + cargo + " to " + shape + " bogie.");
        } catch (CargoSafetyException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment validation completed.");
        }
    }
}

// Main Application
public class TrainConsistApp {
    public static void main(String[] args) {
        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        b1.assignCargo("Petroleum");  // Safe assignment

        GoodsBogie b2 = new GoodsBogie("Rectangular");
        b2.assignCargo("Petroleum");  // Unsafe assignment triggers exception

        GoodsBogie b3 = new GoodsBogie("Rectangular");
        b3.assignCargo("Coal");       // Safe assignment
    }
}
