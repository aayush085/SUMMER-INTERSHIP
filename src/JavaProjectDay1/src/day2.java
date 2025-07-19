public class day2 {
    public static void main(String[] args) {
//     int age = 20;
//     if (age > 18){
//         System.out.println("eligible for vote");}
//         else{
//             System.out.println("not eligible");}


        int marks=-95;
        if (marks < 0 || marks > 100) {
            System.out.println("marks not valid");
        } else if (marks >= 90) {
            System.out.println("Grade: outstanding");
        } else if (marks >= 80) {
            System.out.println("Grade: verygood");
        } else if (marks >= 70) {
            System.out.println("Grade: good");
        } else if (marks >= 60) {
            System.out.println("Grade: average");
        } else if (marks >= 50) {
            System.out.println("Grade: pass");
        } else {
            System.out.println("Grade: Fail");
        }
        }
     }


