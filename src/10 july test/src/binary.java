import java.util.Arrays;

public class binary {
    public static void main(String[] args) {
        int []arr = {43, 44, 56,57,60,62,91};
        int target = 3;
        Arrays.sort(arr);
        for (int i = 0; i < args.length; i++) {
        }
        System.out.println(Arrays.toString(arr));
        int index = Arrays.binarySearch(arr,3);
        System.out.println(index);
//        if (index>=0) {
//            System.out.println(" element found in arr"  +index);
//        }else{
//            System.out.println("element not found in arr" +index);
//        }
    }
}
