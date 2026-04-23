package figure;
public class Square11
{
    float side;
	float area;
	public Square11(float a)
	{
	    side = a;
	}
	public void calarea()
	{
	    area = side * side;
		System.out.println("Area of the square =" +area);
	}
}
