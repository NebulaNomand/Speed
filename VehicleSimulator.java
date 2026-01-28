import java.util.Scanner;

public class VehicleSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial state
        int gear = 1;
        double speed = 0.0;
        boolean isBraking = false;

        System.out.println("--- Simple Vehicle Speed Simulator ---");
        System.out.println("Controls: Enter gear (1-5) and if braking (true/false)");

        while (true) {
            System.out.print("\nEnter Gear (1-5) or 0 to exit: ");
            gear = scanner.nextInt();

            if (gear == 0)
                break;

            System.out.print("Are brakes applied? (true/false): ");
            isBraking = scanner.nextBoolean();

            // Calculate Speed Logic
            speed = calculateSpeed(gear, isBraking);

            System.out.println("------------------------------------");
            System.out.printf("Current Status: Gear %d | Braking: %b\n", gear, isBraking);
            System.out.printf("Current Speed: %.2f km/h\n", speed);
            System.out.println("------------------------------------");
        }

        scanner.close();
        System.out.println("Engine shut down.");
    }

    /**
     * Logic: Speed increases with gear rank,
     * but drops significantly if brakes are applied.
     */
    public static double calculateSpeed(int gear, boolean braking) {
        if (braking) {
            return gear * 5.5; // Significant reduction if braking
        }

        return switch (gear) {
            case 1 -> 15.0;
            case 2 -> 35.0;
            case 3 -> 60.0;
            case 4 -> 90.0;
            case 5 -> 120.0;
            default -> 0.0;
        };
    }
}