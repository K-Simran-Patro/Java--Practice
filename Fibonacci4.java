import java.lang.*;
class Fibonacci4
{
    public static void main(String args[])
	{
	    int i,a,b,c;
	    System.out.println("Enter a number = ");
		int n = Integer.parseInt(args[0]);
		a = 0;
		b = 1;
		System.out.print(+a+" \t "+b);
		for(i=3;i<=n;i++)
		{
		    c=a+b;
			System.out.print("\t"+c);
			a=b;
			b=c;
		}
	}
}