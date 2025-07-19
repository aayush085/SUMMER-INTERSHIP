import java.util.Arrays;
public class arrays {
    public static void main(String[] args) {
        int [][]arr={{1,2,3},{4,5,6,7},{9,87,6,}};
        System.out.println(Arrays.deepToString(arr));
        int [][]arr1=new int [3][3];
        arr1[0][0]=5;
        arr1[0][1]=5;
        arr1[0][2]=8;
        arr1[1][0]=6;
        arr1[1][1]=5;
        arr1[1][2]=456;
        arr1[2][0]=58;
        arr1[2][1]=9;
        arr1[2][2]=4;
        System.out.print(Arrays.deepToString(arr1));
        int a = arr[2][2];
        System.out.println(a);
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                System.out.print(arr1[i][j]);
            }
            System.out.println();

        }
    }
}
