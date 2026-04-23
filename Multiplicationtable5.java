import java.lang.*;
class Multiplicationtable5
{
    public static void main(String args[])
	{
	    int j=1;
		System.out.println("Enter the number for multiplication table= ");
		int m = Integer.parseInt(args[0]);
		System.out.println("Enter the limit for multiplication table= ");
		int n = Integer.parseInt(args[1]);
		if(m<n)
		{
		    while(j<=n)
		    {
		        System.out.println(+m+" * "+j+" = "+(m*j));
			    j++;
            }		
		}
		else
		{
		    System.out.println("Wrong choice");
		}
	}
}