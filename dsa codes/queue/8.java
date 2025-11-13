class Main {
    public static void main(String[] args) {
        try {
            throw new Exception("Database connection failed");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}