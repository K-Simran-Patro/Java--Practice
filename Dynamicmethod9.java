//Write a java program to demonstarte dynamic method dispatch
import java.util.*;
class Animal 
{
    void makeSound() 
	{
        System.out.println("Some sound");
    }
}
class Dog extends Animal 
{
    void makeSound() 
	{
        System.out.println("Bark");  
    }
}

class Cat extends Animal 
{
    void makeSound() 
	{
        System.out.println("Meow");
    }
}
public class Dynamicmethod9 
{
    public static void main(String[] args) 
	{
        Animal animal1 = new Animal();
        Animal animal2 = new Dog();
        Animal animal3 = new Cat();
        animal1.makeSound(); // Some sound
        animal2.makeSound(); // Bark
        animal3.makeSound(); // Meow
    }
}
