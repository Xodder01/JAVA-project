import java.util.*;
public class Main {
    static int countTwos(int n){
        int c=0;
        while(n>0){
            if(n%10==2) c++;
            n/=10;
        }
        return c;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(countTwos(n));
    }
}