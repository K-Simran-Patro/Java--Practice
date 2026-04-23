import java.lang.*;
class Primeinput
{
    public static void main(String args[])
    {
        int flag=0;
		System.out.println("Enter a number");
		int n = Integer.parseInt(args[0]);
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
               flag++;
            }
        }
        if(flag == 2)
        {
            System.out.println("The given number is prime = "+n);
        }
        else
        {
            System.out.println("The given number is not prime = "+n);
        }
    }
}