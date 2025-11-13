import java.util.Scanner;
import java.util.ArrayList;
class P32 {
    private int id;
    private String name;
    private ArrayList<Integer> grades = new ArrayList<Integer>();
    public void setId(int id){this.id=id;}
    public int getId(){return id;}
    public void setName(String n){name=n;}
    public String getName(){return name;}
    public void addGrade(int g){ if (g>=0 && g<=100) grades.add(g); }
    public ArrayList<Integer> getGrades(){return grades;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P32 s = new P32();
        s.setId(sc.nextInt());
        sc.nextLine();
        s.setName(sc.nextLine());
        int g = sc.nextInt();
        s.addGrade(g);
        System.out.println(s.getId()+" "+s.getName()+" "+s.getGrades());
        sc.close();
    }
}
