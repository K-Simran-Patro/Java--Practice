import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
/*<applet>
*<code = DrawingApplet.html
  height = 200
  width = 200>
  **/
public class DrawingApplet extends Applet {

    public void paint(Graphics g) {
        // Set background color
        setBackground(Color.WHITE);

        // Draw lines
        g.setColor(Color.RED);
        for (int i = 0; i < 10; i++) {
            g.drawLine(20, 20 * i, 200, 20 * i);
        }

        // Draw rectangles
        g.setColor(Color.BLUE);
        for (int i = 0; i < 10; i++) {
            g.drawRect(50 + (i * 10), 50 + (i * 10), 100 - (i * 20), 100 - (i * 20));
        }

        // Draw circles
        g.setColor(Color.GREEN);
        for (int i = 0; i < 10; i++) {
            g.drawOval(250 + (i * 10), 50 + (i * 10), 100 - (i * 20), 100 - (i * 20));
        }

        // Draw arcs
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 10; i++) {
            g.drawArc(400 + (i * 10), 50 + (i * 10), 100 - (i * 20), 100 - (i * 20), 0, 180);
        }
    }
	public static void main(String[] args)
    {
        new MyFrame();
    }
}
