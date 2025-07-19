//interface shape{
//    double area();
//    double parameter();
//    default void printdetails(){
//        System.out.println("shape details :");
//    }
//}
//class circle implements shape{
//    private double radius;
//       public circle(double radius){
//        this.radius=radius;
//      }
//        public double area(){
//            return Math.PI * radius * radius;
//        }
//    public double parameter() {
//        return 2 * Math.PI *radius;
//    }
//
//    @Override
//    public double area2() {
//        return 0;
//    }
//
//    public void printdetails() {
//        System.out.println(radius);
//    }
//}
//class rectangle implements shape{
//    private double length;
//    private  double breadth;
//    private double hieght ;
//
//    @Override
//    public double area( double length,double breadth,double hieght) {
//        return  length*breadth*hieght;
//    }
//}
//
//public class INTERFACE {
//    public static void main(String[] args) {
//        circle obj = new circle(0.5 );
//        rectangle a=new rectangle()
//        obj.area();
//        obj.parameter();
//        obj.printdetails();
//    }
//}
