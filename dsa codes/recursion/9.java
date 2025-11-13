public class Main {
    static boolean prime(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++) if(n%i==0) return false;
        return true;
    }
    public static void main(String[] args){
        for(int i=2;i<100;i++){
            if(prime(i)&&prime(i+2)) System.out.println(i+" and "+(i+2));
        }
    }
}