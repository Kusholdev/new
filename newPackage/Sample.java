package newPackage;
class Account{
    public String name;
    protected String email;
    private String password;
    public void setPassword(String password){
        this.password= password;
    }
    public void display(){
        System.out.println("name: " + name);
        System.out.println("email: " + email);
        System.out.println("Password: " + password);
    }
}
public class Sample {
    public static void main(String[] args) {
        Account account1 = new Account();
        account1.name= "Apna college";
        account1.setPassword("Abcd");
        account1.email = "ranjan@gmail.com";
        account1.display();
    }
}
