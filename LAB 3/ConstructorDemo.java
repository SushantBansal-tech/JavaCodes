//package LAB 3;

class Parent {
    public Parent() {
        System.out.println("Parent: 0-arguments constructor called");
    }

    public Parent(String message) {
        System.out.println("Parent: Parameterized constructor called with message: " + message);
    }
}

class Child extends Parent {
    public Child() {
        super();
        System.out.println("Child: 0-arguments constructor called");
    }

    public Child(String message) {
        super(message);
        System.out.println("Child: Parameterized constructor called with message: " + message);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating constructors:");
        Parent parent1 = new Parent();
        Parent parent2 = new Parent("Hello from Parent");

        Child child1 = new Child();
        Child child2 = new Child("Hello from Child");

        System.out.println("\nDemonstrating automatic constructor creation of parent class:");
        Child child3 = new Child(); 
    }
}

