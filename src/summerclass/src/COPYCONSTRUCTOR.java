class copyc{
    String NAME;
    int age;
    String ADD;
    public copyc( String NAME, int age, String ADD){
        this.ADD = ADD;
        this.NAME = NAME;
        this.age = age;
    }
    public copyc(copyc car){
        this.NAME = car.NAME;
        this.age = car.age;
        this.ADD = car.ADD;
    }
}

public class COPYCONSTRUCTOR {
    public static void main(String[] args) {
        copyc car =new copyc("bmw",12,"doon");
        System.out.println(car.ADD);
        System.out.println(car.age);
        System.out.println(car.NAME);

    }
}
