//Write a JAVA Program to implement types of constructors. 
class Constructor13
{
    public static void main(String args[])
	{
	    Product R = new Product();
		Product R1 = new Product(5,10);
		Product R2 = new Product(R1);
	}
}
class Product
{
    int x,y,z;
	Product()
	{
		
		x=5;
		y=3;
		System.out.println("Product of two numbers with default constructor = "+(x*y));
	}
    Product(int a, int b)
	{
	    x = a;
		y = b;
		System.out.println("Product of two numbers with parameterized constructor = "+(x*y));
	}
	Product(Product obj)
	{
	    x = obj.x;
		y = obj.y;
		System.out.println("Product of three numbers with constructor overloading = "+(x*y));
	}
}
	