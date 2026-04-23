import java.lang.*;
class Application
{
    public static void main(String args[])
	{
		mathoperation m = new mathoperation();
	    double a = m.mul(4.0,5.0);
		double b = m.divide(25.0,5.0);
		System.out.println("A=" +a);
		System.out.println("B=" +b);
	}
}
class mathoperation
{
    static double mul(double x, double y)
	{
	    return (x*y);
	}
	static double divide(double x , double y)
	{
	    return (x/y);
	}
}
