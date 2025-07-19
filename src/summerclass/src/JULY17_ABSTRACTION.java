abstract class Animal {
    abstract void sound();
    void eat() {
        System.out.println("This animal eats food.");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks bhaw bhaw.....");
    }
}
class cat extends Dog{
    void sound(){
        System.out.println("CAt SOUND  MEOW -MEOW.......");
    }
}
public class JULY17_ABSTRACTION {
    public static void main(String[] args) {
        cat d = new cat();
        Dog c = new Dog();
        c.sound();
        d.sound();
        d.eat();

    }
}