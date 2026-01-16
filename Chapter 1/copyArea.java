import java.applet.*;
import java.awt.*;

public class copyArea extends Applet
{
	public void paint(Graphics g)
	{
        g.drawRect(10, 10, 50, 50);
	g.copyArea(10, 10, 50, 50, 20, 20);
	}	
}
