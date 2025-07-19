import java.util.Arrays;
public class array1 {
    public static void main(String[] args) {
        int []arr ={ 1,2,3,4,5,6};
        int []arr1=new int[5];
        arr1[0] = 89;
        arr1[1] = 8;
        arr1[2] = 9;
        arr1[3] = 8089;
        Arrays.fill(arr1,10);
        System.out.println(Arrays.toString(arr1));
        int[] copy = Arrays.copyOf(arr,arr.length);
        System.out.println(Arrays.toString(copy));
        System.out.println(Arrays.equals(arr,copy));
        System.out.println(Arrays.equals(arr1,copy));
        int index = Arrays.binarySearch(arr,0);
        System.out.println(index);
//
//        int []arr={2,4,5,6,7};
        int []arr3= new int [5];

        System.out.println(Arrays.toString(arr3));
//        System.out.println(arr1[0]);
//        for (int i = 0; i < arr.length; i++)
//            System.out.print(arr[i]);
//        arr.sort(arr);
//        System.out.println(arr.toString(arr));

    }
}
