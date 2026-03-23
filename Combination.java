import java.util.Scanner;

public class Combination {

   
    private static final double ORGANIC_A = 2.4;
    private static final double ORGANIC_B = 1.05;

    private static final double SEMI_DETACHED_A = 3.0;
    private static final double SEMI_DETACHED_B = 1.12;

    private static final double EMBEDDED_A = 3.6;
    private static final double EMBEDDED_B = 1.20;


    private static final double[] PRODUCT_DRIVERS = {1.0, 1.0, 1.0}; 
    private static final double[] HARDWARE_DRIVERS = {1.0, 1.0, 1.0}; 
    private static final double[] PERSONNEL_DRIVERS = {1.0, 1.0, 1.0};
    private static final double[] PROJECT_DRIVERS = {1.0, 1.0, 1.0};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the size of the software in LOC: ");
        double size = scanner.nextDouble();

        System.out.print("Enter the type of project (1: Organic, 2: Semi-Detached, 3: Embedded): ");
        int projectType = scanner.nextInt();

        
        System.out.print("Enter product driver values (3 values): ");
        for (int i = 0; i < PRODUCT_DRIVERS.length; i++) {
            PRODUCT_DRIVERS[i] = scanner.nextDouble();
        }

        System.out.print("Enter hardware driver values (3 values): ");
        for (int i = 0; i < HARDWARE_DRIVERS.length; i++) {
            HARDWARE_DRIVERS[i] = scanner.nextDouble();
        }

        System.out.print("Enter personnel driver values (3 values): ");
        for (int i = 0; i < PERSONNEL_DRIVERS.length; i++) {
            PERSONNEL_DRIVERS[i] = scanner.nextDouble();
        }

        System.out.print("Enter project driver values (3 values): ");
        for (int i = 0; i < PROJECT_DRIVERS.length; i++) {
            PROJECT_DRIVERS[i] = scanner.nextDouble();
        }

        double effort = 0;
        double time = 0;

        switch (projectType) {
            case 1: // Organic
                effort = ORGANIC_A * Math.pow(size, ORGANIC_B);
                break;
            case 2: // Semi-Detached
                effort = SEMI_DETACHED_A * Math.pow(size, SEMI_DETACHED_B);
                break;
            case 3: // Embedded
                effort = EMBEDDED_A * Math.pow(size, EMBEDDED_B);
                break;
            default:
                System.out.println("Invalid project type.");
                return;
        }

        
        for (double driver : PRODUCT_DRIVERS) {
            effort *= driver;
        }
        for (double driver : HARDWARE_DRIVERS) {
            effort *= driver;
        }
        for (double driver : PERSONNEL_DRIVERS) {
            effort *= driver;
        }
        for (double driver : PROJECT_DRIVERS) {
            effort *= driver;
        }

        time = 2.5 * Math.pow(effort, 0.35); 

        // Output the results
        System.out.printf("Estimated Effort: %.2f Person-Months%n", effort);
        System.out.printf("Estimated Time: %.2f Months%n", time);

        scanner.close();
    }
}