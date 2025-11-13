class Main {
  public static void main(String[] args) {
    int[] a={10,5,8,20};
    int min=a[0],max=a[0];
    for(int i:a){
      if(i<min)min=i;
      if(i>max)max=i;
    }
    System.out.println(max+" "+min);
  }
}