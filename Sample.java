import java.lang.*;
import java.util.*;
class Arithematicoperationinput
{
    public static void main(String args[])
	{
	    System.out.println("Enter two number");
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		System.out.println("Additions = "+(a+b));
		System.out.println("Substraction = "+(a-b));
		System.out.println("Multiplication = "+(a*b));
		System.out.println("Division = "+(a/b));
	}
}
