import java.lang.*;
class Palindrome
{
    public static void main(String args[])
	{
	    int rev=0,r,n=121,a=n;
		while(n>0)
		{
		   r = n%10;
		   rev = rev*10+r;
		   n = n/10;
	    }
	    if(a==rev)
		{
		   System.out.println("It is a palindrome number : " +a);
	    }
		else
        {
            System.out.println("It is not a palindrome number : " +a);
        }
    }
}
	