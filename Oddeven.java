import java.lang.*;
class Oddeven
{
    public static void main(String args[])
	{
	    int i,n=10,ev=0,od=0;
		for(i=1;i<=n;i++)
		{
		    if(i%2==0)
			{
			    ev++;
			}
			else
			{
			    od++;
			}
			
		}
		System.out.println("Total number of odd number = "+od);
		System.out.println("Total number of even number = "+ev);
	}
}