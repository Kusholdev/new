package Performance;

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposite Amount: " + amount);
        }

    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw amount: " + amount);
        }

        else {
            System.out.println("Insufficient balace");
        }

    }

    public void accountHolderDetails() {
        System.out.println("Acoount Holder name: " + accountHolder);
        System.out.println("Account Balance: " + balance);
    }

    public void newbalance() {
        System.out.println("New Balance: " + balance);
    }

}

public class SimpleBankAccount {
    public static void main(String[] args) {
        BankAccount B1 = new BankAccount("John", 1000);

        // showing account Holder details
        B1.accountHolderDetails();

        // deposit
        B1.deposit(500);
        B1.newbalance();
        
        // after withdraw
        B1.withdraw(200);
        B1.newbalance();
    }
}
