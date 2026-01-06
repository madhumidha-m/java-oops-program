package static_employee;

public class EmployeeTest {

    public static void main(String[] args) {

        Employee e1 = new Employee("Anu");
        Employee e2 = new Employee("Ravi");
        Employee e3 = new Employee("Priya");

        e1.displayEmployee();
        e2.displayEmployee();
        e3.displayEmployee();

        System.out.println("Total Employees: " + Employee.getEmployeeCount());
    }
}

