public class 20 {
    public static void main(String[] args) {
        int[] arr = {5,3,1,4,2};
int min = arr[0];
for(int n:arr) if(n<min) min=n;
System.out.println("Smallest: " + min);
    }
}