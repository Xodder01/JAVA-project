import java.util.*;
public class Main {
    static double futureValue(double inv,double rate,int years){
        return inv*Math.pow(1+rate/100,years);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double inv=sc.nextDouble(), rate=sc.nextDouble();
        int years=sc.nextInt();
        System.out.println(futureValue(inv,rate,years));
    }
}