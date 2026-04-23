import java.lang.*;
import java.util.Scanner;
class Operations
{
   public static void main(String args[])
   {
       int a=43 , b=27,choice;
       System.out.println("   Enter your choice from the below table: ");
       System.out.println("----------------------------------------------");
       System.out.println("1. Addition of two numbers");
       System.out.println("2. Substraction of two numbers");
       System.out.println("3. Multiplication of two numbers");
       System.out.println("4. Division of two numbers");
       Scanner sc = new Scanner(System.in);
       choice = sc.nextInt();
       switch(choice)
       {
          case 1:
          {
             System.out.println("Sum of "+a+" and "+b+" = "+(a+b));
             break;
          }
          case 2:
          {
             System.out.println("Difference of "+a+" and "+b+" = "+(a-b));
             break;
          }
          case 3:
          {
             System.out.println("Product of "+a+" and "+b+" = "+(a*b));
             break;
          }
          case 4:
          {
             System.out.println("Quotient of "+a+" and "+b+" = "+(a/b));
             break;
          }
          default:
          {
             System.out.println("Wrong choice"); 
          }
      }
   }
}