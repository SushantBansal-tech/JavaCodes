//package LAB2;

public class Shape {
   
    public static double calculateArea(double radius) {
        return Math.PI * Math.pow(radius, 2);
    }
    
    public static double calculateArea(double width, double length) {
        return width * length;
    }
    
    public static double calculateAreaOfCylinder(double radius, double height) {
        return Math.PI * Math.pow(radius, 2) * height;
    }
    
    public static void main(String[] args) {
        double circleArea = calculateArea(5.0);
        System.out.println("Area of Circle: " + circleArea);

        double rectangleArea = calculateArea(4.0, 6.0);
        System.out.println("Area of Rectangle: " + rectangleArea);

        double cylinderArea = calculateAreaOfCylinder(3.0, 8.0);
        System.out.println("Area of Cylinder: " + cylinderArea);
    }
}
