import java.applet.*;
import java.awt.*;

public class getFont extends Applet
{
	public void paint(Graphics g)	
	{
		g.drawString("Hello, Java!", 50, 50);
		Font currentFont = g.getFont();
		System.out.println("Current font: " + currentFont);


	}	
}
