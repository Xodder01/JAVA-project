public class Main5 {
public static void main(String[] args) {
int limit = 30;
int threads = 3;
PrimeSumThread[] pts = new PrimeSumThread[threads];
int range = (limit-2+1)/threads;
int start=2;
for(int i=0;i<threads;i++){
int end = (i==threads-1)?limit:(start+range-1);
pts[i]=new PrimeSumThread(start,end);
pts[i].start();
start = end+1;
}
int total=0;
for(PrimeSumThread p:pts){try{p.join(); total+=p.getSum();}catch(Exception e){}}
System.out.println("Sum of primes up to "+limit+" = "+total);
}
}
class PrimeSumThread extends Thread{
int s,e,sum=0;
PrimeSumThread(int s,int e){this.s=s;this.e=e;}
public void run(){for(int n=s;n<=e;n++) if(isPrime(n)) sum+=n;}
public int getSum(){return sum;}
boolean isPrime(int x){if(x<2) return false; for(int i=2;i*i<=x;i++) if(x%i==0) return false; return true;}
}