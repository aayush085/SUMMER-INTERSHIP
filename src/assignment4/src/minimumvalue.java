import java.util.Arrays;
public class minimumvalue {
    public static void main(String[] args) {
        int[] arr = {12, 3, 7, 1, 19, -5, 4};
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Minimum value: " + min);
    }
}


 
