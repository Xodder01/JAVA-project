class Main {
    static void throwExample() throws Exception {
        throw new Exception("This is a throws example");
    }
    public static void main(String[] args) {
        try {
            throwExample();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}