class car{
    int MODELYEAR;
    String name;
    String modelcolour ;
    public car(){
     this.modelcolour=" golden";
     this.MODELYEAR = 1990;
     this.name = " bmw";
    }
    public car( String modelcolour,int MODELYEAR, String name){
        this.name=name;
        this.MODELYEAR = MODELYEAR;
        this.modelcolour=modelcolour;
    }
    public car( String modelcolour,int MODELYEAR){
        this.MODELYEAR = MODELYEAR;
        this.modelcolour=modelcolour;
    }

}
public class BMWCAR{
    public static void main(String[] args) {
        car obj =new car();
        System.out.println(obj.modelcolour );
        System.out.println(obj.MODELYEAR);
        System.out.println(obj.name);
        car obj2 = new car("blue",1990,"audi");
       System.out.println(obj2.name + " " + obj2.modelcolour +" "+obj2.MODELYEAR);
       car obj3= new car("red",1999);
        System.out.println(obj3.modelcolour);

    }
}