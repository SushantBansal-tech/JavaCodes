
class Parent {
    Parent() {
        System.out.println("Parent class: 0-arguments constructor");
    }

    Parent(int num) {
        System.out.println("Parent class: Parameterized constructor with num: " + num);
    }
}


class Child extends Parent {
    Child() {
        super(); 
        System.out.println("Child class: Constructor calling using super keyword");
    }

    Child(int num) {
        super(num); 
        System.out.println("Child class: Parameterized constructor with num: " + num);
    }
}

// Main class
public class Q5 {
    public static void main(String[] args) {
        
        Parent parent1 = new Parent();

        Parent parent2 = new Parent(5);

        
        Child child1 = new Child();
        Child child2 = new Child(10);

        
        Child child3 = new Child(); 
    }
}
