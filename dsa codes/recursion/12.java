import java.util.*;
public class Main {
    static boolean middlePoint(int a,int b,int c){
        return a+b==2*c || a+c==2*b || b+c==2*a;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
        System.out.println(middlePoint(a,b,c));
    }
}