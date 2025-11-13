class Main {
    public static void main(String[] args) {
        try {
            try {
                int[] a = new int[5];
                a[10] = 50;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: " + e.getMessage());
            }
            int x = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
    }
}