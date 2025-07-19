public class MYMETHOD {
    static void mymethod(){
        System.out.println(" hello nidhu");
    }
    static int mudit(int a , int b){
        return a + b ;
    }
    static class mythod2{
        public int mythod2(int x ){
            return x + 5;
        }
    }
    public static void main(String[] args) {
        mymethod();
        System.out.println(mudit(90,2));
        mythod2 obj = new mythod2();
        System.out.println(obj.mythod2(5));
    }
}
