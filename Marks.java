import java.lang.*;
class Marks
{
   public static void main(String args[])
   {
       int marks = 72;
       if(marks>=80)
       {
          System.out.println("Grade - A = "+marks);
       }
       else if(marks>=60)
       {
          System.out.println("Grade - B = "+marks);
       }
       else if(marks>=50)
       {
          System.out.println("Grade - C = "+marks);
       }
       else if(marks>=35)
       {
          System.out.println("Grade - D = "+marks);
       }
       else
       {
          System.out.println("Fail = "+marks);
       }
   }
}