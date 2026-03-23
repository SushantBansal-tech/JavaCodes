public class sum {
    public static void main(String[] args) {
       

        // Check if any command-line arguments were provided
        if (args.length == 0) {
            System.out.println("No command-line arguments provided.");
        } else {
            // Iterate through the command-line arguments and print each one
            System.out.println("Command-line arguments:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("args[" + i + "]: " + args[i]);
            }
        }
    }
}
