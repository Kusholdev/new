
 

public class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String accountHolder,double balance){
        this.accountHolder =accountHolder;
        this.balance = balance;
    }
    public void display(){
        System.out.println("Account Holder :  "  +accountHolder + ", "+ "Balance :  "+ balance);
    }

    public void deposit( int amount){
        balance +=amount;
    }
    public void deposit( double amount){
        balance +=amount;
    }





    public static void main(String[] args){
        BankAccount B1 = new BankAccount("Aman" , 1000);
          B1.display();
          B1.deposit(500);
          B1.display();
          B1.deposit(599.5);
          B1.display();
    }
}
