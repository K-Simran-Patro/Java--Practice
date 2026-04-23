import java.lang.*;
class Greatestofthree
{
    public static void main(String args[])
    {
       int a=32,b=60,c=21;
       if(a>b)
       {
          if(a>c)
          {
             System.out.println("The greatest number is "+a);
          }
       }
       else if(b>a)
       {
           if(b>c)
           {
              System.out.println("The greatest number is "+b);
           }
       }
       else
       {
           System.out.println("The greatest number is "+c);
       }
   }
}