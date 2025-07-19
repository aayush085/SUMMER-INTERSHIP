 abstract class Bankaccount{
    protected String accountnumber;
    protected double balance ;
    public Bankaccount(String accountnumber,double balance){
        this.accountnumber=accountnumber;
        this.balance = balance;
    }
    abstract void deposit(double amount);
    abstract void withdraw( double amount);
    abstract void displayDetail();
 }
 class Savingaccount extends Bankaccount{
    public Savingaccount(String accountnumber,double balance){
        super(accountnumber,balance);
    }
    @Override
     void deposit(double amount){
        balance+= amount;
         System.out.println("DEPOSIT $" + amount + " to saving account");
     }
     @Override
     void withdraw(double amount){
         if (amount <= balance) {
             balance-=amount;
             System.out.println("WITHDRAW $" + amount + "from saving account");
         }else {
             System.out.println("Isufficient  balance in saving account");
         }
     }@Override
     void displayDetail(){
         System.out.println("Saving Account " + accountnumber + "Balance $" + balance);
     }
 }
 class CurrentAccount extends Bankaccount{
    public CurrentAccount( String accountnumber,double balance){
        super(accountnumber,balance);
    }
    @Override
     void deposit(double amount){
        balance += amount;
         System.out.println("Deposit $" + amount + " to current account. ");
     }
     @Override
     void withdraw(double amount) {
         if (amount <= balance + 1000) {
             balance -= amount;
             System.out.println("Withdrew ₹" + amount + " from current account.");
         } else {
             System.out.println("Overdraft limit exceeded.");
         }
     }
     @Override
     void displayDetail() {
         System.out.println("Current Account: " + accountnumber + ", Balance: ₹" + balance);
     }
 }

public class BANK_MANAGEMENT_SYSYTEM {
    public static void main(String[] args) {
        Bankaccount acc1 = new Savingaccount("SAV123", 5000);
        Bankaccount acc2 = new CurrentAccount("CUR456", 10000);

        acc1.deposit(1000);
        acc1.withdraw(2000);
        acc1.displayDetail();
        System.out.println();
        acc2.deposit(2000);
        acc2.withdraw(12000); // tests overdraft
        acc2.displayDetail();
    }
}
