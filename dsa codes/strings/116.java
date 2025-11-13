public class Main116{
public static void main(String[]args){
for(int n=1;n<=600;n++){
int sum=0,t=n;int d=String.valueOf(n).length();
while(t>0){int r=t%10; sum+=Math.pow(r,d); t/=10;}
if(sum==n) System.out.print(n+" ");
}
}
}