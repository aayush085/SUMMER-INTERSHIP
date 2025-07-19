abstract class Userr {
    private String name;  // encapsulated
    public Userr(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract void showRole();
}
class Student extends Userr {
    public Student(String name) {
        super(name);
    }
    @Override
    public void showRole() {
        System.out.println(getName() + " is a Student.");
    }
}
public class ABSTRAC_ENCAPSULATION {
    public static void main(String[] args) {
        Student s = new Student("Alice");
        s.showRole();
    }
}
