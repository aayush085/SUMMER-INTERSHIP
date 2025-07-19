class  sharoz{
    int fee_stucture = 38;
}
class mudit extends sharoz{
    int x  = 25;
}
public class INHERITANCE {
    public static void main(String[] args) {
        sharoz obj = new sharoz();
        System.out.println(obj.fee_stucture);
        mudit obj2 = new mudit();
        System.out.println(obj2.x);
        System.out.println();
    }
}
