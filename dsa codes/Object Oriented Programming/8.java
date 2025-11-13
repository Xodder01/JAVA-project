import java.util.Scanner;
class P8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String color = sc.nextLine();
        int duration = sc.nextInt();
        String newColor = sc.next();
        int newDuration = sc.nextInt();
        color = newColor;
        duration = newDuration;
        System.out.println(color + " " + duration + " " + (color.equalsIgnoreCase("green")));
        sc.close();
    }
}
