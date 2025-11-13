import java.util.Scanner;
import java.util.ArrayList;
class P10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String grade = sc.nextLine();
        int add = sc.nextInt();
        sc.nextLine();
        ArrayList<String> courses = new ArrayList<String>();
        for (int i = 0; i < add; i++) {
            courses.add(sc.nextLine());
        }
        int removeIndex = sc.nextInt();
        if (removeIndex >= 0 && removeIndex < courses.size()) {
            courses.remove(removeIndex);
        }
        System.out.println(name + " " + courses);
        sc.close();
    }
}
