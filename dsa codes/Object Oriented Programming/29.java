import java.util.Scanner;
class P29 {
    private int id;
    private String name;
    private double salary;
    public void setId(int i){id=i;}
    public int getId(){return id;}
    public void setName(String n){name=n;}
    public String getName(){return name;}
    public void setSalary(double s){salary=s;}
    public String getSalary(){return String.format("$%.2f",salary);}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P29 e = new P29();
        e.setId(sc.nextInt());
        sc.nextLine();
        e.setName(sc.nextLine());
        e.setSalary(sc.nextDouble());
        System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
        sc.close();
    }
}
