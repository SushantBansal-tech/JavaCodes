
    import java.util.Scanner;

public class reuse {
    static class Room{
        int roomno;
        String roomtype;
        Double roomarea;
        boolean ACmachine;
        public void setData(int r,String t,Double a,boolean ac)
        {
           this.roomno=r;
           this.roomtype=t;
           this.roomarea=a;
           this.ACmachine=ac;
        }
        public void displayData()
        {
          System.out.println("Room numbers are :"+roomno);
          System.out.println("Roomtype is :"+roomtype);
          System.out.println("Room area are :"+roomarea);
          System.out.println("AC MAchines are :"+ACmachine);

        }
    
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create an array to store rooms
        Room rooms = new Room(); // Creating 3 rooms for demonstration

        // Get details for each room and store them in the array
        
            
            System.out.print("Room Number: ");
            int roomNo = scanner.nextInt();

            System.out.print("Room Type: ");
            String roomType = scanner.next();

            System.out.print("Room Area: ");
            double roomArea = scanner.nextDouble();

            System.out.print("Is AC Machine Installed? (true/false): ");
            boolean acMachine = scanner.nextBoolean();

            // Create a new Room object and set its data
          
            rooms.setData(roomNo, roomType, roomArea, acMachine);
        

        // Display details of all rooms
        System.out.println("\nDetails of all Rooms:");
       
            rooms.displayData();
            System.out.println(); // Add an empty line for better readability
        

        scanner.close();
    }
}

    

