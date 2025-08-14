import java.util.Scanner;
public class Kushol2 {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      System.out.println("Enter size of the arrays: ");
    //Taking input for array size using Scanner.
      int size = scanner.nextInt();

    // Declaring and initializing arrays of type int and float.
      int[] num1 = new int[size];
      float[] num2 = new float[size];
      float[] result = new float[size];
      System.out.println("Enter elements for int values: ");
    // Using loops (for loop) to input elements into arrays.
      for( int i = 0 ; i < size ; i++){
        num1[i]=scanner.nextInt();
      }
      System.out.println(("Enter values for Float values:  "));
    
      for( int i = 0 ;i < size ; i++){
        num2[i]=scanner.nextFloat();
      }
    //Performing element-wise division and scaling by 10 on array elements.
      for( int i = 0 ; i<size ; i++){
     result[i]= (num1[i] / num2[i])*10;
      }
    //Printing the results using a loop.
    System.out.println("final result : ");
    for( int i = 0 ; i < size ;i++){
             System.out.println("Result[" + i + "] = " + result[i]);
    }
    // 	Closing scanner is  done here.
 scanner.close();
    }
}
