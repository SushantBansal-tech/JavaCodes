class Parent {
    int num = 10;
    void display() {
        System.out.println("This is the display method of Parent class");
    }
}

class Child extends Parent {
    int num = 20;

    @Override
    void display() {
        System.out.println("This is the display method of Child class");
    }
    void callParentMethod() {
        System.out.println("Value of num in Parent class: " + super.num);
        super.display();
    }
}

public class Super {
    public static void main(String[] args) {
       
        Child child = new Child();
        child.callParentMethod();
    }
}
