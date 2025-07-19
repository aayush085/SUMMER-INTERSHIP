public class reverse{
    public static void main(String[] args) {
        System.out.println(aayush("wow i am very beautifull"));
    }
    public static String aayush( String aayu){
        if (aayu.isEmpty()) {
            return aayu;
        }else {
            return aayush( aayu.substring(1)+ aayu.charAt(0));
        }
    }
}
