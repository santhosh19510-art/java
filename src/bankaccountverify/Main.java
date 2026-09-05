package bankaccountverify;
abstract class Employee {

    public   int employeeId;

    public Employee(int employeeId) {
        this.employeeId = employeeId;
    }

    public void displayId() {
        System.out.println("Employee ID: " + employeeId);
    }

    public abstract void work();
}

class Developer extends Employee {

    public Developer(int employeeId) {
        super(employeeId);
    }

    @Override
    public void work() {
        System.out.println(employeeId);
        System.out.println("Developer is coding");
    }
}

public class Main {

    public static void main(String[] args) {

        Employee employee = new Developer(101);

        employee.displayId();
        employee.work();
    }
}