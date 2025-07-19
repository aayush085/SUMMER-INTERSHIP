class areas{
    public void area(int length , int breadth){
        System.out.println( length * breadth);
    }
    public void area(double length , double breadth){
        System.out.println( length * breadth);
    }
    public void area(double length , double breadth,double height){
        System.out.println( length * breadth * height);
    }
    public void area(String name){
        System.out.println( name);
    }
}
public class method_overloading{
    public static void main(String[] args) {
        areas obj = new areas();
        obj.area("aayush");
        obj.area(8,2);
        obj.area(2.1,8.7);
        obj.area(2,3,6);
    }
}
