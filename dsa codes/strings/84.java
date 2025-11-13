class Main {
  public static void main(String[] args) {
    int[] a = {10,20,30,40};
    int s=0;
    for(int i:a) s+=i;
    System.out.println(s/a.length);
  }
}