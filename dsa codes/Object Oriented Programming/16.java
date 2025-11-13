import java.util.Scanner;
abstract class Shape {
    abstract double area();
    abstract double perimeter();
}
class Rect extends Shape {
    double w,h;
    Rect(double w,double h){this.w=w;this.h=h;}
    double area(){return w*h;}
    double perimeter(){return 2*(w+h);}
}
class Circ extends Shape {
    double r;
    Circ(double r){this.r=r;}
    double area(){return Math.PI*r*r;}
    double perimeter(){return 2*Math.PI*r;}
}
class Tri extends Shape {
    double a,b,c;
    Tri(double a,double b,double c){this.a=a;this.b=b;this.c=c;}
    double area(){double s=(a+b+c)/2; return Math.sqrt(s*(s-a)*(s-b)*(s-c));}
    double perimeter(){return a+b+c;}
}
class P16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double rw = sc.nextDouble();
        double rh = sc.nextDouble();
        double cr = sc.nextDouble();
        System.out.println(new Rect(rw,rh).area() + " " + new Circ(cr).area() + " " + new Tri(3,4,5).area());
        sc.close();
    }
}
