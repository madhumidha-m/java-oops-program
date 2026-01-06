package static_employee;

public class Employee {

    static String companyName = "ABC Technologies";
    static int employeeCount = 0;

    int employeeId;
    String employeeName;

    Employee(String name) {
        employeeName = name;
        employeeId = ++employeeCount;  // auto-generate ID
    }

    static int getEmployeeCount() {
        return employeeCount;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Company Name: " + companyName);
        System.out.println("------------------------");
    }
}

