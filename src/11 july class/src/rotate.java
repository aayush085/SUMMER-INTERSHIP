//public class removesArray {
//    public static void main(String[] args) {
//        int []arr = { 2,21,8,89,51,9,2,77};
//        int arr1 = arr.length;
//        System.out.println(" Elements of array ;"  +arr.length);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(Arrays.stream(arr).toArray());
//            System.out.println(" all element of an array" + arr[i]);
//        }
//
//    }
//
public class rotate{
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5 , 5,8,};
        int[] rotatedArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            rotatedArray[(i + 2) % array.length] = array[i]; // Rotate left by 2 positions
        }
        for (int num : rotatedArray) {
            System.out.print(num + " "); // 3 4 5 1 2
        }
    }
}

