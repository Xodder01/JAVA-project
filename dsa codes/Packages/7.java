package employee;
class Emp {
    String name; int empid; String category;
    double bpay, hra, da, npay, pf, grosspay, incometax, allowance;
    Emp(String name, int id, String cat, double bpay) {
        this.name=name; this.empid=id; this.category=cat; this.bpay=bpay;
    }
    void calculate() {
        hra=bpay*0.1; da=bpay*0.05; pf=bpay*0.12; allowance=bpay*0.08;
        grosspay=bpay+hra+da+allowance; incometax=grosspay*0.1; npay=grosspay-(pf+incometax);
    }
    void display() {
        System.out.println("Emp Name: "+name+" | ID: "+empid+" | Net Pay: "+npay);
    }
}
public class Main {
    public static void main(String[] args) {
        Emp e=new Emp("John",101,"A",50000);
        e.calculate();
        e.display();
    }
}
