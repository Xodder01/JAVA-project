public class 21 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,4,1,5};
java.util.Set<Integer> set = new java.util.LinkedHashSet<>();
for(int n:arr) set.add(n);
for(int n:set) System.out.print(n+" ");
    }
}