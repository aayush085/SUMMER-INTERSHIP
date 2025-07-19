import java.util.Arrays;

public class reverseArray {
    public static void main(String[] args) {
        System.out.println(" the array is:");
        String []arr1={" nidhi ", " sharoz ", " mudit ", " mohit "," vennet " };
        System.out.println(Arrays.deepToString(arr1));
        System.out.println(" the reverse array is:");
        for (int i =  arr1.length-1; i>=0 ; i--) {
            System.out.print( arr1[i]);

        }

    }
}
