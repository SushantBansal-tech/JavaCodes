
package P1;
public  class Person {
    protected int id;
    protected String name;
    protected int age;
    protected String phoneNumber;
    protected String address;
    protected int experience;

    public Person(int id, String name, int age, String phoneNumber, String address, int experience) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.experience = experience;
    }

    public void printDetail() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Address: " + address);
        System.out.println("Experience: " + experience + " years");
    }
}

// public   class Employee extends Person {
//     private double basicSalary;

//     public Employee(int id, String name, int age, String phoneNumber, String address, int experience, double basicSalary) {
//         super(id, name, age, phoneNumber, address, experience);
//         this.basicSalary = basicSalary;
//     }

//     public double calculateSalary() {
//         if (experience < 5) {
//             return basicSalary + (basicSalary * 1.0) + (basicSalary * 0.3);
//         } else {
//             return basicSalary + (basicSalary * 1.0) + (basicSalary * 0.3) + (basicSalary * 0.2 * (experience - 5));
//         }
//     }
// }

// public   class Staff extends Person {
//     private double consolidatedSalary;

//     public Staff(int id, String name, int age, String phoneNumber, String address, int experience, double consolidatedSalary) {
//         super(id, name, age, phoneNumber, address, experience);
//         this.consolidatedSalary = consolidatedSalary;
//     }

//     public double getConsolidatedSalary() {
//         return consolidatedSalary;
//     }
// }



