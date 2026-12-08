import java.util.*;

class Person{
    private String name;
    public void setName(String str){
        this.name = str;
    }
    public String getName(){
        return name;
    }
}

class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void makeSound(){
        System.out.println("Animal is producing sound");
    }
}

class Dog extends Animal{
    @Override
    void makeSound(){
        System.out.println("Dog is barking");
    }
}
class Cat extends Animal{
    @Override
    void makeSound(){
        System.out.println("Cat Meowing");
    }
}

class Vehical{
    void start(){
        System.out.println("The Vehical has been Started");
    }
}
class Car extends Vehical{
    void drive(){
        System.out.println("You are Driving the car");
    }
}
public class OOPDrill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // Person ( Ecapsulation)
        /*System.out.println("Enter the name:-");
        String name = sc.next();
        Person p1 = new Person();
        p1.setName(name);
        System.out.println(p1.getName());*/
        
        // Dog (Inheritance)
        Dog d = new Dog();

        // Vehical
        Car c = new Car();
        c.start();
        c.drive();


        sc.close();
    }
}
