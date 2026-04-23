import java.lang.*;
class Sampleclassfactorial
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
