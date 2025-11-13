class Employee {
    void work() {
        System.out.println("Employee working");
    }
    double getSalary() {
        return 30000;
    }
}
class HRManager extends Employee {
    void work() {
        System.out.println("HR Manager recruiting");
    }
    void addEmployee() {
        System.out.println("Employee added");
    }
}
public class Main4 {
    public static void main(String[] args) {
        HRManager h = new HRManager();
        h.work();
        System.out.println(h.getSalary());
        h.addEmployee();
    }
}
