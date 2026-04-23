import java.lang.*;
class Series4
{
    public static void main(String args[])
	{
	    int i,j,k=1;
		for(i=1;i<=3;i++)
		{
		    for(j=1;j<=i;j++)
			{
			    System.out.print(+k+ "\t");
				k++;
			}
			System.out.println();
		}
	}
}