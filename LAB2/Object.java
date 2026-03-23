//package LAB2;

public class Object {
    // Parent class
static class ObjectOriented {
    void abstraction() {
        System.out.println("Object Oriented: Abstraction - Hides the implementation details and shows only the necessary features of an object.");
    }
    
    void polymorphism() {
        System.out.println("Object Oriented: Polymorphism - Ability of an object to take on many forms.");
    }

    void inheritance() {
        System.out.println("Object Oriented: Inheritance - Ability of a class to inherit properties and behavior from another class.");
    }
}

// Child class inheriting from ObjectOriented
static class JavaLanguage extends ObjectOriented {
    void persistence() {
        System.out.println("Java Language: Persistence - Ability to store and retrieve data from a database or file system.");
    }

    void interfaces() {
        System.out.println("Java Language: Interfaces - Define a contract for what methods a class must implement.");
    }
}


    public static void main(String[] args) {
        // Creating an object of JavaLanguage class
        JavaLanguage java = new JavaLanguage();

        // Accessing methods from JavaLanguage class
        java.persistence();
        java.interfaces();

        // Accessing methods from parent class ObjectOriented
        java.abstraction();
        java.polymorphism();
        java.inheritance();
    }
}
