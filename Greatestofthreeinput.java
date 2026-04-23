import java.lang.*;
import java.util.*;
class Greatestofthreeinput
{
    public static void main(String args[])
	{
	    System.out.println("Enter three number");
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		if(a>b)
		{
		    if(a>c)
			{
			    System.out.println("The greatest number is = " +a);
			}
		}
		else if(b>c)
		{
		    System.out.println("The greatest number is = " +b);
		}
		else
		{
		    System.out.println("The greatest number is = " +c);
		}
	}
}