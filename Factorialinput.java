import java.lang.*;
class Factorialinput
{
    public static void main(String args[])
    {
        int fact=1;
		System.out.println("Enter a number");
		int n = Integer.parseInt(args[0]);
        for(int i=1;i<=n;i++)
        {
           fact= fact*i;
        }
        System.out.println("Factorial of the number = "+fact);
    }
}