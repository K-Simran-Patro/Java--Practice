import java.lang.*;
class Sampleclassinput
{
    public static void main(String args[])
    {
	    System.out.println("Enter two number");
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		Rectangle s = new Rectangle();
		s.getdata(a,b);
	}
}
class Rectangle
{
    int length,width;
	void getdata(int x, int y)
	{
	    length = x;
		width = y;
		System.out.println(" Length = "+length);
		System.out.println(" Width = "+width);
	}
}














































