public class question {
    public static void main(String[] args) {
//       int num = 67;
//        if (num % 2 == 0) {
//            System.out.println("Even");
//        } else {
//            System.out.println("Odd");
//        }

            int a = 5, b = 10;
            System.out.println("Before swap: a = " + a + ", b = " + b);

            int temp = a;
            a = b;
            b = temp;

            System.out.println("After swap: a = " + a + ", b = " + b);

    }
}

