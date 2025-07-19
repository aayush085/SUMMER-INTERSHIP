import java.util.Arrays;
import java.util.Scanner;
public class questions {
    public static void main(String[] args) {
//        String  [][]arr={new String[]{"aayush"," kumar"," mudit"},
//        {"sahroz"," sahroz"," sahroz"},
//                {"himamshu","  mudit"," mudit"}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j]);
//            }
////      System.out.print(Arrays.deepToString(arr));
//        System.out.println();

//            Scanner aayush = new Scanner(System.in); //     {string value lene ke liye ye use krenge}
//            System.out.println(" enter your name");
//            String name =aayush.nextLine();
//            System.out.println(name);
//
////            Scanner mudit = new Scanner(System.in);
////            int age = mudit.nextInt();
////            System.out.println(mudit);
        Scanner scanner =new Scanner(System.in);
        System.out.println(" enter the name of student");
        String name =scanner.nextLine();
        System.out.println("enter the age of student");
        int age = scanner.nextInt();
        System.out.println("enter the class of student");
        int class1 = scanner.nextInt();
        System.out.println(scanner);
        System.out.println(" enter roll number");
        int roll = scanner.nextInt();
        System.out.println(roll);
        System.out.println(" enter  address");
       String address = scanner.nextLine();
       System.out.println(address);
        System.out.println(" enter marks");
        int marks= scanner.nextInt();
        scanner.nextLine();
        System.out.println(marks);
        System.out.println(" enter section");
        char section = scanner.nextLine().charAt(9);
        System.out.println(scanner);



    }

}
