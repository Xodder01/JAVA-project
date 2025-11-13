class Person {
    private String first;
    private String last;
    Person(String f, String l) { this.first = f; this.last = l; }
    String getFirstName() { return first; }
    String getLastName() { return last; }
}
class EmployeeP extends Person {
    private String job;
    private int id;
    EmployeeP(String f, String l, String j, int id) {
        super(f, l);
        this.job = j;
        this.id = id;
    }
    String getLastName() {
        return super.getLastName() + " (" + job + ")";
    }
    int getEmployeeId() { return id; }
}
public class Main7 {
    public static void main(String[] args) {
        EmployeeP e = new EmployeeP("John", "Doe", "Engineer", 123);
        System.out.println(e.getFirstName());
        System.out.println(e.getLastName());
        System.out.println(e.getEmployeeId());
    }
}
