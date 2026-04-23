import java.lang.*;
class Reverseofnumberinput
{
    public static void main(String args[])
    {
        int rem,r=0;
		System.out.println("Enter a number");
		int n = Integer.parseInt(args[0]);
        while(n>0)
        {
           rem=n%10;
           r=10*r+rem;
           n=n/10;
        }
        System.out.println("Reverse of the number = "+r);
    }
}