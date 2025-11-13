import java.util.Date;
class MyDate extends Date {
    void showDate() {
        System.out.println("Current Date (inherited): " + this);
    }
}
class Main {
    public static void main(String[] args) {
        MyDate d = new MyDate();
        d.showDate();
    }
}
