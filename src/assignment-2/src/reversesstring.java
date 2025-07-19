public class reversesstring {
    public static void main(String[] args) {
        String original = "Hello MUDIT";
        String reversed = "";

        // Loop through the string from end to start
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
    }
}
