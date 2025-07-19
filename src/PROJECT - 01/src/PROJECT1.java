import java.util.*;
public class PROJECT1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" enter  a number of student ");
        int numStudent = scanner.nextInt();
        for (int i = 1; i < numStudent; i++) {
            System.out.println("ENTER A NAME OF STUDENT ");
            String name = scanner.next();
            System.out.print(" enter student marks (out of 100) ");
            int marks = scanner.nextInt();
            String grade;
            if (marks == 90) {
                grade = "A";
            } else if (marks >= 80) {
                grade = "B";
            } else if (marks >= 70) {
                grade = "C";
            } else if (marks >= 33) {
                grade = "JUST PASS";
            } else {
                grade = "FAIL";
            }
            System.out.println(" STUDENT NAME " +name);
            System.out.println( "ENTER MAARKS " + marks);
            System.out.println( "ENTER MAARKS " + grade);


            if(grade.equals("A") ||grade.equals("B")){
                System.out.println("STUDENT PERFORM WELL");
            }else if(grade.equals("C") ) {
                System.out.println(" GOOD PERFORMANCE");
            } else if (grade.equals("JU=0ST PASS")){
                System.out.println(" STUDENT NEED IMPROVEMENT");
            }else {
                System.out.println("STUDENT IS FAIL");
            }
            System.out.println();
        }
        scanner.close();
}}
