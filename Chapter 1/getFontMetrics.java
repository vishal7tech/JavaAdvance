import java.applet.*;
import java.awt.*;

public class getFontMetrics extends Applet
{
	public void paint(Graphics g)	
	{
		g.drawString("Hello, Java!", 50, 50);
		FontMetrics metrics = g.getFontMetrics();
		int fontHeight = metrics.getHeight();
		System.out.println("Font height: " + fontHeight);

	}	
}
