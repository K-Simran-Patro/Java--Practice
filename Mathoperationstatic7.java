//Write a java program to demonstrate static member data and static member method
import java.lang.*;
class Operation
{
    static double add(double x, double y)
	{
	    return(x+y);
	}
	static double sub(double x, double y)
	{
	    return(x-y);
	}
    static double mul(double x, double y)
	{
	    return(x*y);
	}
	static double divide(double x, double y)
	{
	    return(x/y);
	}
}
class Mathoperationstatic7
{
    public static void main(String args[])
	{
	    double a = Operation.add(55.0,33.0);
		double b = Operation.sub(25.0,3.0);
		double c = Operation.mul(15.0,3.0);
		double d = Operation.divide(25.0,5.0);
		System.out.println("Addition = " +a);
		System.out.println("Substraction = " +b);
		System.out.println("Multiplication = " +c);
		System.out.println("Divide = " +d);
	}
}