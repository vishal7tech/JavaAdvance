import java.applet.*;
import java.awt.*;

public class getColor extends Applet
{
	public void paint(Graphics g)	
	{
		g.setColor(Color.BLUE);
		g.fillRect(50, 50, 100, 50);
		Color currentColor = g.getColor();
		System.out.println("Current color: " + currentColor);

	}	
}
