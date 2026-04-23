//Write a java program to implement inheritance and demonstrate use of method overriding
import java.util.*;
class Classroom 
{
	void show()
	{
		System.out.println("Inside show() method of Classroom class");
	}
}
class SectionA extends Classroom 
{
	void show()
	{
		System.out.println("Inside show() method of SectionA class");
	} 
}
class Students extends SectionA 
{
	void show()
	{
		System.out.println("Inside show() method of Students class");
	}
}
public class GFG10
{
	public static void main(String[] args)
	{
		Classroom classroom = new Classroom();
		Classroom sectionA = new SectionA();
		Classroom students = new Students();
		classroom.show();
		sectionA.show();
		students.show();
	}
}
