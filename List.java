import java.util.ArrayList; // import ArrayList Class

public class List {
    public static void main(String[] args) {
        ArrayList<String> Cars = new ArrayList<String>(); //create ArrayList Object
        Cars.add("Volvo");
        Cars.add("Toyota");
       Cars.add("Axios");
       System.out.println(Cars);
       
       Cars.add(0,"Mozila"); // insert element at the beginning of the list
       System.out.println(Cars);

  System.out.println(Cars.get(0));

//   Setting an element
  Cars.set(0,"Alpha");
  System.out.println("After setting an element: " + Cars);
  
//   remove 
Cars.remove(0);
System.out.println( "After Remove an element"+ Cars);

 System.out.println(Cars.size());


    }

    
}
