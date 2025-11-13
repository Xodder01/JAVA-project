class EmployeeBase {
    String name;
    double salary;
    String title;
    EmployeeBase(String name, double salary, String title) {
        this.name = name; this.salary = salary; this.title = title;
    }
    double calculateBonus() { return salary * 0.1; }
    void generateReport() { System.out.println(name + " report"); }
}
class Manager extends EmployeeBase {
    Manager(String n, double s) { super(n,s,"Manager"); }
    double calculateBonus() { return salary * 0.2; }
    void manageProject() { System.out.println("Managing project"); }
}
class Developer extends EmployeeBase {
    Developer(String n, double s) { super(n,s,"Developer"); }
    double calculateBonus() { return salary * 0.15; }
    void work() { System.out.println("Developing"); }
}
class Programmer extends EmployeeBase {
    Programmer(String n, double s) { super(n,s,"Programmer"); }
    double calculateBonus() { return salary * 0.12; }
}
public class Main10 {
    public static void main(String[] args) {
        Manager m = new Manager("Alice", 80000);
        Developer d = new Developer("Bob", 70000);
        Programmer p = new Programmer("Carol", 60000);
        System.out.println(m.calculateBonus());
        System.out.println(d.calculateBonus());
        System.out.println(p.calculateBonus());
        m.generateReport();
        d.generateReport();
        p.generateReport();
    }
}
