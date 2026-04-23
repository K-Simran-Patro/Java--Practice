import java.lang.*;
class Number5
{
    public static void main(String args[])
	{
	    int i,n=10;
		for(i=1;i<=n;i++)
		{
		    if(i==5)
			{
			    continue;
			}
			System.out.println(+i+ "\t");
		}
	}
}