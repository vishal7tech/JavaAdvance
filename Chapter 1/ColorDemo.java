import java.applet.*;
import java.awt.*;

public class ColorDemo extends Applet
{
	public void paint(Graphics g)
	{
		Color c1=new Color(255,100,100);
		g.setColor(c1);
		g.drawLine(10,10,50,50);
		g.setColor(Color.blue);
		g.drawOval(10,50,100,100);
	}
}