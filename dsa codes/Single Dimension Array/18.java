public class 18 {
    public static void main(String[] args) {
        int[] arr = {5,3,1,4,2};
int max = arr[0];
for(int n:arr) if(n>max) max=n;
System.out.println("Largest: " + max);
    }
}