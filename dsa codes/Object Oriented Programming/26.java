import java.util.Scanner;
class P26 {
    private String name;
    private int age;
    private String country;
    public void setName(String n){name=n;}
    public String getName(){return name;}
    public void setAge(int a){age=a;}
    public int getAge(){return age;}
    public void setCountry(String c){country=c;}
    public String getCountry(){return country;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P26 p = new P26();
        p.setName(sc.nextLine());
        p.setAge(sc.nextInt());
        sc.nextLine();
        p.setCountry(sc.nextLine());
        System.out.println(p.getName()+" "+p.getAge()+" "+p.getCountry());
        sc.close();
    }
}
