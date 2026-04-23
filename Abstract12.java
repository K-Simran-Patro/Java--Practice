//Write a program to demonstrate abstract class and abstract methods 
abstract class Quadilateral
{
    void quad()
	{
	    System.out.println("It has 4 sides");
	}
	abstract void sides();
	abstract void vertices();
}
class Rectangle extends Quadilateral
{
    void sides()
	{
	    System.out.println("\n Rectangle has 4 sides");
	}
    void vertices()
	{
	    System.out.println("\n Rectangle 4 vertices");
	}
}
class Square extends Quadilateral
{
    void sides()
	{
	    System.out.println("\n Square has 4 sides");
	}
	void vertices()
	{
	    System.out.println("\n Square has 4 vertices");
	}
	void diagonals()
	{
	    System.out.println("\n There are two diagonals in Square");
	}
}
public class Abstract12
{
    public static void main(String args[])
	{
	    Rectangle r = new Rectangle();
		r.sides();
		r.vertices();
		Square t = new Square();
		t.sides();
		t.vertices();
		t.diagonals();
	}
}