
class Employee {

    int employeeId;
    String employeeName;
    String department;
    double salary;

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: " + salary);
    }
    double calculateAnnualSalary() {
        return salary * 12;
    }
    void increaseSalary(double amount) {
        salary = salary + amount;
    }
}
class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.employeeId = 101;
        emp.employeeName = "Lalitha";
        emp.department = "Testing";
        emp.salary = 30000;
      
        emp.displayDetails();
        System.out.println("Annual Salary: "+ emp.calculateAnnualSalary());
        emp.increaseSalary(5000);
        System.out.println("Annual Salary: "+ emp.calculateAnnualSalary());
    }
}
