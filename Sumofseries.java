import java.lang.*;
class Sumofseries
{
    public static void main(String args[])
	{
	    int i=1,n=5,sum=0;
		do
		{
		    sum = sum+i;
			i++;
		}
		while(i<=n);
		System.out.println("Sum ="+sum);
	}
}