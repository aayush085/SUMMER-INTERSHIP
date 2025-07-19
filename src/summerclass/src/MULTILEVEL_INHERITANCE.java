class add {
   int a= 10;
   int b = 20;
   void mudit(){
       System.out.println("ADDITION OF TWO NUMBER  " +(a + b ));
   }
}
class sub extends add  {
    void mudit1 (){
        System.out.println("SUBTRACTION OF TWO NUMBER  " +(b-a));
    }
}
class mul extends sub{
    void mudit2(){
        System.out.println("MULTIPLE OF TWO NUMBER  "+(a*b));
    }
}
public class MULTILEVEL_INHERITANCE {
    public static void main(String[] args) {
        mul obj = new mul();
        obj.mudit();
        obj.mudit1();
        obj.mudit2();
    }
}
