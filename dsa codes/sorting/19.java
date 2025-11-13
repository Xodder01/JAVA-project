abstract class EmpA {
    abstract double calculateSalary();
    abstract void displayInfo();
}
class ManagerA extends EmpA {
    double salary;
    ManagerA(double s){ salary = s; }
    double calculateSalary(){ return salary + 5000; }
    void displayInfo(){ System.out.println("Manager salary:" + calculateSalary()); }
}
class ProgrammerA extends EmpA {
    double salary;
    ProgrammerA(double s){ salary = s; }
    double calculateSalary(){ return salary + 2000; }
    void displayInfo(){ System.out.println("Programmer salary:" + calculateSalary()); }
}
public class Main19 {
    public static void main(String[] args) {
        new ManagerA(70000).displayInfo();
        new ProgrammerA(50000).displayInfo();
    }
}
