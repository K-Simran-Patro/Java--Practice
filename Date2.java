import java.lang.*;
class Date2
{
    public static void main(String args[])
	{
		int c=0;
		Scanner sc = next int(System.in);
		System.out.println("Enter the date to check");
		int d = Integer.parseInt(args[0]);
		System.out.println("Enter the month to check = ");
		int m = Integer.parseInt(args[1]);
		System.out.println("Enter the year to check = ");
		int y = Integer.parseInt(args[2]);
		while(y>0)
		{
		    y=y/10;
		    c++;
		}		
		if((d>=1 && d<31) && (m>=1 && m<=12) && (c==4))
		{
			System.out.println("It is a valid date");
		}
		else
		{
			 System.out.println("It is not a valid date");
		}
	}
}
			