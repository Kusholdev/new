package labPerformance;

abstract class BankAccount {
    protected String accountNumber;
    protected double accountBalace;

    public BankAccount(String accountNumber, double accountBalace) {
        this.accountNumber = accountNumber;
        this.accountBalace = accountBalace;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAccountBalace() {
        return accountBalace;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            accountBalace += amount;
            System.out.println("Deposite Amount: " + amount);
        }

    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= accountBalace) {
            accountBalace -= amount;
            System.out.println("Withdraw amount: " + amount);
        }

        else {
            System.out.println("Insufficient balace");
        }

    }

    public abstract void calculateInterest();
}

class SavingsAccount2 extends BankAccount {
    private double interestRate = 4.0;

    public SavingsAccount2(String accountNumber, double accountBalace) {
        super(accountNumber, accountBalace);
    }
    public void calculateInterest(){
        double interest = (accountBalace * interestRate) / 100;
        System.out.println("Interest Rate for Saving Account : "+ interest);
    }
}
class CurrentAccount extends BankAccount{
    private double overDrafLimit = 2000;
    public CurrentAccount(String accountNumber, double accountBalace){
       super(accountNumber,accountBalace);
    }
    // override
     public void withdraw(double amount) {
        if (amount > 0 && (accountBalace + overDrafLimit) >= amount) {
           accountBalace  -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
    // override
    public void calculateInterest(){
        System.out.println("Interest for Current Account: 0.0%");
    }
}

public class BankSystem {
 public static void main(String[] args) {
    BankAccount[] accounts = new BankAccount[2];
    accounts[0]= new SavingsAccount2("sa223" ,5000);
    accounts[1]= new CurrentAccount("sw223",4000);

    // Test Savings account
    accounts[0].deposit(2000);
    accounts[0].calculateInterest();
    System.out.println();
    // test currentAccount
    accounts[1].withdraw(4000);
    accounts[1].calculateInterest();
 }
}
