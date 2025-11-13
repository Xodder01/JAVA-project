import java.util.Arrays;
public class Main3 {
public static void main(String[] args) {
int[] arr = {5,2,9,1,6,3,8,4};
int mid = arr.length/2;
int[] a = new int[mid];
int[] b = new int[arr.length-mid];
for(int i=0;i<mid;i++) a[i]=arr[i];
for(int i=mid;i<arr.length;i++) b[i-mid]=arr[i];
Thread t1 = new Thread(new Sorter(a));
Thread t2 = new Thread(new Sorter(b));
t1.start(); t2.start();
try{t1.join(); t2.join();}catch(Exception e){}
int[] merged = merge(a,b);
System.out.println(Arrays.toString(merged));
}
static int[] merge(int[] a,int[] b){
int[] r=new int[a.length+b.length];int i=0,j=0,k=0;
while(i<a.length && j<b.length){if(a[i]<=b[j]) r[k++]=a[i++]; else r[k++]=b[j++];}
while(i<a.length) r[k++]=a[i++];
while(j<b.length) r[k++]=b[j++];
return r;
}
}
class Sorter implements Runnable{
int[] arr;
Sorter(int[] arr){this.arr=arr;}
public void run(){java.util.Arrays.sort(arr);}
}