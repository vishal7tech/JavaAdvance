import java.applet.*;
import java.awt.*;

public class setColor extends Applet
{
	public void paint(Graphics g)	
	{
		g.setColor(Color.BLUE);
		g.fillRect(150, 150, 50, 50);
	}	
}
