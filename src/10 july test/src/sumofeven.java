public class sumofeven {
    public static void main(String[] args) {
        int n = 5;
        int sum = recursion(n);
        System.out.println("Sum of  natural numbers is: "  + sum);
    }static int recursion(int n) {
        if (n == 1) {
            return 1;
        }
        return n + recursion(n - 1) ;
    }
}
