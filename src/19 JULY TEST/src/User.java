public abstract class User {
    protected String userId;
    protected String name;
    public abstract void requestBook(String bookId);
    public abstract void bookwithdraw(int bookwithdraw);
    public abstract void bookreturn(int date);
}
