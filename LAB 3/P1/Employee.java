package P1;
import P1.Person;
public   class Employee extends Person {
        private double basicSalary;
    
        public Employee(int id, String name, int age, String phoneNumber, String address, int experience, double basicSalary) {
            super(id, name, age, phoneNumber, address, experience);
            this.basicSalary = basicSalary;
        }
    
        public double calculateSalary() {
            if (experience < 5) {
                return basicSalary + (basicSalary * 1.0) + (basicSalary * 0.3);
            } else {
                return basicSalary + (basicSalary * 1.0) + (basicSalary * 0.3) + (basicSalary * 0.2 * (experience - 5));
            }
        }
    }
    
