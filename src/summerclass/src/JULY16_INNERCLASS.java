//class ankit {
//    void A(){
//        System.out.println("hello world");    //FOR NON - STATIC
//    } public class sharoz{
//        void B(){
//            System.out.println("hello mudit");
//        }
//    }
//}
 class ankit {
     public void A(){
        System.out.println("hello world");    // FOR NON - STATIC
    } static class sharoz{
        void B(){
            System.out.println("hello mudit");
        }
    }
}
public class JULY16_INNERCLASS {
    public static void main(String[] args) {
        ankit obj3 = new ankit();
        obj3.A();
        ankit.sharoz obj4 = new ankit.sharoz();
        obj4.B();
//        ankit obj = new ankit();                       // FOR NON - STATIC
//        ankit.sharoz obj1 =obj.new sharoz();
//         obj.A();
//         obj1.B();

    }
}
