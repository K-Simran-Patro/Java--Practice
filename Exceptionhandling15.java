//Write a program to implement the concept of exception handling by creating user defined exception
import java.util.*;
class InvalidAgeException extends Exception
{
    public InvalidAgeException(String message)
	{
	    super(message);
	}
}
class User
{
	private String name;
	private int age;
	public User(String name,int age) throws InvalidAgeException
	{
		if(age<0 || age>120)
		{
			throw new InvalidAgeException("Invalid age");
		}
	    this.name=name;
		this.age=age;
	}
	public void displayinfo()
	{
		System.out.println("Name:"+this.name);
		System.out.println("Age:"+this.age);
	}
}
public class Exceptionhandling15
{
    public static void main(String args[])
    {  
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter user name:");
		String name=sc.nextLine();
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		try
		{
			User user = new User(name,age);
            user.displayinfo();
		}
		catch(InvalidAgeException e)
		{
			System.out.println(e.getMessage());
		}
	}
}