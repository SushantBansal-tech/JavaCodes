import P1.Person;
import P1.Employee;
import P1.Staff;
public class Q13 {
    public static void main(String args[]){
        Employee employee = new Employee(1, "Sushant Bansal", 30, "1234567890", "123 Main St", 6, 50000);
        System.out.println("Employee Details:");
        employee.printDetail();
        System.out.println("Salary: $" + employee.calculateSalary());

       
        Staff staff = new Staff(2, "Aryan Raj Upadhyaya", 25, "0987654321", "456 Park Ave", 3, 35000);
        System.out.println("\nStaff Details:");
        staff.printDetail();
        System.out.println("Consolidated Salary: $" + staff.getConsolidatedSalary());
    }
    
}
