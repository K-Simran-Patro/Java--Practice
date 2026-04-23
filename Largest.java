import java.lang.*;
import java.util.Scanner;
class Largest
{
   public static void main(String args[])
   {
        int a,b,c;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number : ");
		a = sc.nextInt();
		System.out.println("Enter the second number : ");
		b = sc.nextInt();
		System.out.println("Enter the third number : ");
		c = sc.nextInt();
		if(a>b && a>c)
		{
		   if(b>c)
		   {
		       System.out.println("The largest number is : " +a);
			   System.out.println("The second largest number is : " +b);
		   }
		   else
		   {
		       System.out.println("The largest number is : " +a);
			   System.out.println("The second largest number is : " +c);
		   }
	   }
	   else if(b>a && b>c)
	   {
	       if(a>c)
		   {
		       System.out.println("The largest number is : " +b);
			   System.out.println("The second largest number is : " +a);
		   }
		   else
		   {
		       System.out.println("The largest number is : " +b);
			   System.out.println("The second largest number is : " +c);
		   }
	   }
       else if(c>b && c>a)
	   {
	       if(a>b)
		   {
		       System.out.println("The largest number is : " +c);
			   System.out.println("The second largest number is : " +a);
		   }
		   else
		   {
		       System.out.println("The largest number is : " +c);
			   System.out.println("The second largest number is : " +b);
		   }       
	   }
   }
}