package Polymorphism;

class Employee{
    void work(){
        System.out.println("Employee is working");
    }
    void displayRole(){
        System.out.println("Employee role");
    }
}
class Developer extends Employee{
    @Override
    void displayRole() {
        System.out.println("Developer role");
    }

    @Override
    void work() {
        System.out.println("Developer is working");
    }
    void writeCode(){
        System.out.println("Developer is writing code");
    }
}
class Manager extends Employee{
    @Override
    void work() {
        System.out.println("manager is working");
    }

    @Override
    void displayRole() {
        System.out.println("Manager Role");
    }

    void conductMeeting(){
        System.out.println("Manager is conducting a meeting");
    }

}
public class runtimeinstanceofupdowncasting {
    public static void main(String[] args) {
        Employee employee;
        employee = new Developer();
        employee.displayRole();
        employee.work();
        if(employee instanceof Developer) {
            Developer developer = (Developer) employee;
            developer.writeCode();
        }
        employee = new Manager();
        employee.displayRole();
        employee.work();
        if(employee instanceof Manager){
            Manager manager = (Manager) employee;
            manager.conductMeeting();
        }

    }
}
