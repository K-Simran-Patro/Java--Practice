import java.lang.*;
class Prime
{
    public static void main(String args[])
    {
        int n=125,flag=0;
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