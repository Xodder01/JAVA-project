import java.util.Scanner;
class P31 {
    private String company, model;
    private int year;
    private double mileage;
    public void setCompany(String c){company=c;}
    public String getCompany(){return company;}
    public void setModel(String m){model=m;}
    public String getModel(){return model;}
    public void setYear(int y){year=y;}
    public int getYear(){return year;}
    public void setMileage(double m){mileage=m;}
    public double getMileage(){return mileage;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P31 c = new P31();
        c.setCompany(sc.nextLine());
        c.setModel(sc.nextLine());
        c.setYear(sc.nextInt());
        c.setMileage(sc.nextDouble());
        System.out.println(c.getCompany()+" "+c.getModel()+" "+c.getYear()+" "+c.getMileage());
        sc.close();
    }
}
