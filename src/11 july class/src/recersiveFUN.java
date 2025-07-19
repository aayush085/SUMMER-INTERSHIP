public class recersiveFUN {
    public static void main(String[] args) {
        System.out.println(reverseString("AAYUSH KUMAR"));
    }
     public static String reverseString(String str ){
         if (str.isEmpty()) {
             return str;
         }else {
             return reverseString(str.substring(1)) + str.charAt(0);
         }
     }
};

