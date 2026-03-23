package P1;
import P1.Person;

public   class Staff extends Person {
    private double consolidatedSalary;

    public Staff(int id, String name, int age, String phoneNumber, String address, int experience, double consolidatedSalary) {
        super(id, name, age, phoneNumber, address, experience);
        this.consolidatedSalary = consolidatedSalary;
    }

    public double getConsolidatedSalary() {
        return consolidatedSalary;
    }
}