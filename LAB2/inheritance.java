// Parent class
class Animal {
    // Method to make sound
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class inheriting from Animal
class Dog extends Animal {
    // Overriding the makeSound method of Animal
    //@Override
    void makeSound() {
        System.out.println("Dog barks");
    }
}

// Another child class inheriting from Animal
class Cat extends Animal {
    // Overriding the makeSound method of Animal
   // @Override
    void makeSound() {
        System.out.println("Cat meows");
    }
}

public class inheritance {
    public static void main(String[] args) {
        // Creating objects of both child classes
        Dog dog = new Dog();
        Cat cat = new Cat();

        // Calling the overridden methods
        dog.makeSound();
        cat.makeSound();
    }
}
