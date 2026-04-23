import java.lang.*;
class Reverseofnumber
{
    public static void main(String args[])
    {
        int n=125,rem,r=0;
        System.out.println("The number to reverse is = "+n);
        while(n>0)
        {
           rem=n%10;
           r=10*r+rem;
           n=n/10;
        }
        System.out.println("Reverse of the number = "+r);
    }
}