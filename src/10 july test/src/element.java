import java.lang.reflect.Array;

 public class element {
     public static void main(String[] args) {
         int[] arr = {2, 4, 3, 7, 5, 32, 49};
         int specific_element = 3;
         for (int i = 0; i < args.length; i++) {
             if (specific_element == arr[i]) {
                 System.out.println("ELEMENT FOUND IN ARRAY :");
             }


         }
         System.out.println(" Element not found333");

 }}
