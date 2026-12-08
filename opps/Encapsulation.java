class BankAccount{
    private double balance;
    public void deposit(double amount){
        if( amount > 0){
            balance += amount;
        } 
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public double getBalance(){
        return balance;
    }
}   
public class Encapsulation{
    public static void main(String[] args){
        BankAccount account = new BankAccount();
        account.deposit(1000);
        System.out.println("Balance: " + account.getBalance());
        account.deposit(-500); // Invalid deposit
        System.out.println("Balance: " + account.getBalance());
        // we can't access the balance directly because it's private
        // account.balance = 500; // This will cause a compilation error
    }
}