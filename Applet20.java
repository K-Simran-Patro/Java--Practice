//Write a JAVA program to demonstrate the life cycle of applet.
/* 
<applet code="Applet20.class" width="300" height="300"> 
</applet> 
*/	
import java.applet.Applet;
import java.awt.Graphics;
public class Applet20 extends Applet
{
	public void init()
	{
		System.out.println("Applet initialized");
	}
	public void start()
	{
		System.out.println("Applet started");
	}
	public void paint(Graphics g)
	{
		System.out.println("Applet painted");
	}
	public void stop()
	{
		System.out.println("Applet stopped");
	}
	public void destroy()
	{
		System.out.println("Applet destroyed");
	}
}
