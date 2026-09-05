package smartemployeemixedquestionabsinter;

abstract class Employee {

    protected int employeeId;
    protected String employeeName;
    protected int salary;

    public Employee(int employeeId, String employeeName, int salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    abstract void work();

    public void DisplayDetails() {
        validateSalary();
        System.out.println("Employee Id : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Employee Salary : " + salary);
    }

    private void validateSalary() {
        System.out.println("Salary validation completed");
    }

    static String compname = "ABC Technologies";

    static void showCompanyName() {
        System.out.println("this is the company name: " + compname);
    }

    final String COMPANY_COUNTRY = "India";


}

interface Workable {
    String COMPANY_POLICY = "Follow company policies";
    int MAX_WORKING_HOURS = 8;

    void workTask();

    default void workstatus() {

        Validatework();
        System.out.println("Employee is Working");
    }

    static void workrules() {
        System.out.println("Employees must follow company rules");
    }

    private void Validatework() {
        System.out.println("Work validation completed");
    }

}

interface Reportable {
    void generateReport();
}

interface Promotable {
    void getPromotion();
}

class Developer extends Employee implements Workable, Reportable {
    public Developer(int employeeId, String employeeName, int salary) {
        super(employeeId, employeeName, salary);
    }

    @Override
    void work() {
        System.out.println("developer is working");
    }

    @Override
    public void workTask() {
        System.out.println("Developer completed work task");
    }

    @Override
    public void generateReport() {
        System.out.println("Developer report generated");
    }
}

class Manager extends Employee implements Workable, Promotable {
    public Manager(int employeeId, String employeeName, int salary) {
        super(employeeId, employeeName, salary);
    }

    @Override
    void work() {
        System.out.println("Manager is managing the team");
    }

    @Override
    public void workTask() {
        System.out.println("Manager completed work task\n");
    }

    @Override
    public void getPromotion() {
        System.out.println("Manager received promotion");
    }

    @Override
    public void workstatus() {
        Validatework();
        System.out.println("Manager is working");
    }

    private void Validatework() {
        System.out.println("Work is validated");
    }
}

public class Main {
    public static void main(String[] args) {
        Workable.workrules();

        Employee employee;
        Developer developer = new Developer(87, "Santhosh", 10000);
        employee = developer;
        employee.DisplayDetails();
        employee.work();
        Manager manager = new Manager(93, "Shanmuga", 20000);
        employee = manager;
        employee.DisplayDetails();
        employee.work();
        Workable workable;
        Reportable reportable;
        Promotable promotable;
        workable = developer;
        workable.workstatus();
        workable.workTask();
        Workable.workrules();
        reportable = developer;
        reportable.generateReport();
        workable = manager;
        promotable = manager;
        workable.workTask();
        workable.workstatus();
        promotable.getPromotion();
        Employee.showCompanyName();
        Workable.workrules();
        System.out.println(Employee.compname);
        System.out.println(Workable.COMPANY_POLICY);
        System.out.println(Workable.MAX_WORKING_HOURS);


    }
}
