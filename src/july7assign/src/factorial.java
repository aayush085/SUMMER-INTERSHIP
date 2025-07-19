public class factorial {
    public static void main(String[] args) {
        int num = 6;
        long a = 1;

        for (int i = 1; i <= num; i++) {
            a = a*i;
        }

        System.out.println("Factorial of number is: " + a);
    }
}
