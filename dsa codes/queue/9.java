class Main {
    public static void main(String[] args) {
        try {
            throw new Exception("Driver connection failed: invalid path or credentials");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}