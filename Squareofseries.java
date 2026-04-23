import java.lang.*;
class Squareofseries
{
    public static void main(String args[])
	{
	    int i=1,n=5;
		double square=0, sum=0;
		do
		{
		    square=Math.pow(i,2);
		    sum = sum+square;
			i++;
		}
		while(i<=n);
		System.out.println("Sum ="+sum);
	}
}