public class Student {
    // public static int count = 0;  //class variable


    public String name= "Dummy_name";  //instance variable
    public String id ="Dummy_123"; //instance variable
    public int pencil  = 5 ;
    // method overloading -
    // 1.function name same 
    // 2.parameter number different.
    // 3. parameter order different.
    // This method is method overloading.

    public void method1(){ //instance mehtod
        System.out.println("Hello");
         
    }
    public int method1(int pencil){ //instance mehtod
        this.pencil = this.pencil + this.pencil;
        return this.pencil;
    }
    public void method1(int n,String n2){ //instance mehtod
        System.out.println(n + " "+ n2);
    }
    public void method1(String n2,int n){ //instance mehtod
        System.out.println(n2 + " "+ n);
    }
    
}
 //can't access without object - instance varible
 // int n temporary local variable - just access in method 1
 // static - that variable will not dependent to any object
//  here Dummy_name & id is default valut. if not declare then show that.