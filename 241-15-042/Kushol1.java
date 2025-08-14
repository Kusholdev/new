import java.util.Scanner;
public class Kushol1 {
    public static void main(String[] args){
        // Using Scanner class to take user input.
       Scanner scanner = new Scanner(System.in);
       System.out.println(("Enter two numbers :   "));

    // Storing input values in integer variables.
       int num1 = scanner.nextInt();
       int num2 = scanner.nextInt();

       int sum = 0 ;
    //Performing addition operation on two integers.
       sum = num1 + num2;
       System.out.println("Sum of two numbrs is :"+ sum);
       
        // Closing the scanner to avoid resource leaks.
         scanner.close();
    }
   
}
