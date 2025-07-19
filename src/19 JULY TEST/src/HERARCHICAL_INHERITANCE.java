class VC{
    String COllege_name;
    void nidhi(String name){
        System.out.println(   name  +  "    I AM THE HEAD OF THIS DEPATMENT ; " );
    }
}
class Resistrar extends VC{
    void mudit(String name){
        System.out.println(  name  + "    I AM THE RESISTRAR OF THIS COLLEGE :");
    }
}
class Examinor extends VC{
    void sharoz( String name){
        System.out.println(   name   +  "    I AM THE RESISTRAR OF THIS COLLEGE .. HA..HA HA : " );
    }
}
public class HERARCHICAL_INHERITANCE {
    public static void main(String[] args) {
        VC obj = new VC();
        obj.COllege_name= "VEER MADHAV SINGH BHANDARI UTTARAKHAND TECHNINAL UNIVERSITY";
        System.out.println(obj.COllege_name);
        obj.nidhi("TRIPTA GUPTA");
        Resistrar obj2 = new Resistrar();
        obj2.mudit("MUDIT AGGARWAL");
        Examinor obj3 = new Examinor();
        obj3.sharoz(" V.K PATEL");
    }
}
