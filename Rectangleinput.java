import java.lang.*;
class Rectangleinput
{
    public static void main(String args[])
    {
	    System.out.println("Enter two number");
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		Rectangle s = new Rectangle();
		s.getdata(a,b);
		Area ar = new Area();
		ar.getdata(a,b);
		Perimeter p = new Perimeter();
		p.getdata(a,b);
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
class Area
{
    int length,width,area;
	void getdata(int x, int y)
	{
		length = x;
		width = y;
	    area=length*width;
		System.out.println(" Area of the Rectangle = "+area);
	}
}
class Perimeter
{
    int length,width,perimeter;
	void getdata(int x, int y)
	{
		length = x;
		width = y;
	    perimeter=2*(length+width);
		System.out.println(" Perimeter of the Rectangle = "+perimeter);
	}
}