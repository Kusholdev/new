package Abstraction;
// abstract class
abstract class Animal{  

    // abstract method
    public abstract void makeSound();
    public void sleep(){
        System.out.println("Sleeping");
    }
}
class Dog extends Animal{
   
    public void makeSound(){
           System.out.println("Animal is barking");
    }
}
public class Main {
    public static void main(String[] args) {
        Dog myDogAnimal = new Dog();
        myDogAnimal.makeSound();
        myDogAnimal.sleep();
    }
}
