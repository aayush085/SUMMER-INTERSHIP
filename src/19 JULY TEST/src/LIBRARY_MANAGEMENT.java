
abstract class User1{
    protected String userId;
    protected String name;
    public abstract void requestBook(String bookId);
    public abstract void bookwithdraw(int bookwithdraw);
    public abstract void bookreturn(int date);
}
class Students extends User1 {
    @Override
    public void requestBook(String bookId) {
        System.out.println("Student requested book: " + bookId);
    }

    @Override
    public void bookwithdraw(int bookwithdraw) {
        System.out.println("Student requested for book withdraw: " + bookwithdraw);
    }

    @Override
    public void bookreturn(int date) {
        System.out.println("Student has returned the book on date: " + date);
    }
}
public class LIBRARY_MANAGEMENT {
    public static void main(String[] args) {
        User1 obj = new Students();
        obj.userId = "U001";
        obj.name = "John Doe";
        System.out.println(obj.userId);
        System.out.println(obj.name);
        System.out.println();
        obj.requestBook("BK101");
        obj.bookwithdraw(3);
        obj.bookreturn(20250718);
    }
}
