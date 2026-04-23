//Write a java program to define a class, define instance methods for setting and retreiving the value of instance variables and initiate its object
import java.lang.*;
class Factorialclass6
{
    public static void main(String args[])
	{
		System.out.println("Enter a number :");
		int a = Integer.parseInt(args[0]);
		Factorial f = new Factorial();
		f.getdata(a);
		f.display();
	}
}
class Factorial
{
    int fact=1,n,i;
	void getdata(int x)
	{
	    n=x;
		for(i=1;i<=n;i++)
		{
		    fact=fact*i;
		}
	}
	void display()
	{
	    System.out.println("Factorial = "+fact);
	}
}