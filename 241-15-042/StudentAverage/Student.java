package StudentAverage;

public class Student {
   public String name ;
   public String id;
   public int[] marks;
   
   public int getTotal(){
    int total = 0;
    for( int mark : marks){
        total +=mark;
    }
    return total;
   }
   public double  getAverage(){
    return (double) getTotal() / marks.length;
   }
}
