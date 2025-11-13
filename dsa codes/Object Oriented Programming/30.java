import java.util.Scanner;
class P30 {
    private double r;
    public void setR(double r){this.r=r;}
    public double getR(){return r;}
    public double calculateArea(){return Math.PI*r*r;}
    public double calculatePerimeter(){return 2*Math.PI*r;}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        P30 c = new P30();
        c.setR(sc.nextDouble());
        System.out.println(c.calculateArea()+" "+c.calculatePerimeter());
        sc.close();
    }
}
