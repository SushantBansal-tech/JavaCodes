public class Staticdemo {
    // Static variable
    static int count = 0;

    // Static block
    static {
        System.out.println("Inside static block");
        count = 1;
    }

    // Static method
    static void display() {
        System.out.println("Static method: Count is " + count);
    }

    public static void main(String[] args) {
        // Accessing static variable and method directly using class name
        System.out.println("Initial value of count: " + Staticdemo.count);
        Staticdemo.display();

        // Increment count
        count++;
        System.out.println("Value of count after increment: " + count);

        // Call display method again
        display();
    }
}
