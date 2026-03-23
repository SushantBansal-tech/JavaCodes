
    import java.util.Scanner;

public class Geometry {
    
    public static double calculateCircleArea(double radius) {
        if (radius < 0) {
            System.out.println("Error: Radius cannot be negative.");
            return -1;
        }
        return Math.PI * Math.pow(radius, 2);
    }
    
    public static double calculateRectangleArea(double length, double width) {
        if (length < 0 || width < 0) {
            System.out.println("Error: Length and width cannot be negative.");
            return -1;
        }
        return length * width;
    }
    
    public static double calculateTriangleArea(double base, double height) {
        if (base < 0 || height < 0) {
            System.out.println("Error: Base and height cannot be negative.");
            return -1;
        }
        return base * height * 0.5;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("Geometry Calculator");
            System.out.println("1. Calculate the Area of a Circle");
            System.out.println("2. Calculate the Area of a Rectangle");
            System.out.println("3. Calculate the Area of a Triangle");
            System.out.println("4. Quit");
            System.out.print("Enter your choice (1 - 4): ");
            
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter the radius of the circle: ");
                    double radius = scanner.nextDouble();
                    double circleArea = calculateCircleArea(radius);
                    if (circleArea != -1) {
                        System.out.println("Area of the Circle: " + circleArea);
                    }
                    break;
                case 2:
                    System.out.print("Enter the length of the rectangle: ");
                    double length = scanner.nextDouble();
                    System.out.print("Enter the width of the rectangle: ");
                    double width = scanner.nextDouble();
                    double rectangleArea = calculateRectangleArea(length, width);
                    if (rectangleArea != -1) {
                        System.out.println("Area of the Rectangle: " + rectangleArea);
                    }
                    break;
                case 3:
                    System.out.print("Enter the base of the triangle: ");
                    double base = scanner.nextDouble();
                    System.out.print("Enter the height of the triangle: ");
                    double height = scanner.nextDouble();
                    double triangleArea = calculateTriangleArea(base, height);
                    if (triangleArea != -1) {
                        System.out.println("Area of the Triangle: " + triangleArea);
                    }
                    break;
                case 4:
                    System.out.println("Exiting the program...");
                    break;
                default:
                    System.out.println("Error: Invalid choice. Please enter a number between 1 and 4.");
            }
            
            System.out.println();
        } while (choice != 4);
        
        scanner.close();
    }
}

    

