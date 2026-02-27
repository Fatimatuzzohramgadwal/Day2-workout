public class Max {
    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static void main(String[] args) {
        int result1 = max(10, 20);
        int result2 = max(25, 15);

        System.out.println("The larger number between 10 and 20 is: " + result1);
        System.out.println("The larger number between 25 and 15 is: " + result2);
    }
}