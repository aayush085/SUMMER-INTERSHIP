class MUDIT {
     private String name;
     private int age;
    public void ankit (String name, int age){
        this.name=name;
        this.age=age;
    }
    public  void ankit ( MUDIT other ){
        this.name= other.name;
        this.age=other.age;
    }
    public void display(){
        System.out.println(name+age);
    }
}
public class CONSTRUCTOR {
    public static void main(String[] args) {
        MUDIT obj = new MUDIT();
        obj.ankit("ankit",67);
        obj.display();



    }
}
