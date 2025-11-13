class Main {
    public static void main(String[] args) {
        try {
            throw new Exception("SQL operation failed");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}