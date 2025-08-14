// problem bank account
/**
 * Create a class BankAccount with:
 * Variables: accountNumber, name, balance
 * Constructor to initialize them
 * Methods: deposit(), withdraw(), and display()
 */

package JAVAFULL;

public class Bank {
    String accountNumber;
    String name;
    int balance;

    Bank(String accountNumber, String name, int balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }
      public void deposit(int amount){
       balance +=amount;
      }
      public void withdraw( int amount ){
        balance -=amount;
      }
      public void display(){
        System.out.println("Account Number  : " + accountNumber +" ,"+ "Name : " + name+ " ,"+ "Balance: "+balance  );
      }

      public static void main(String[] args) {
        
        Bank person1 = new Bank("1001","Kushol",500);
        person1.display();

        person1.deposit(10000);
        // after deposit money will be
        person1.display();

        person1.withdraw(500);
        // after withdraw money will be
        person1.display();
      }
}
