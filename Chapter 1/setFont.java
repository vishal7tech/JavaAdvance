import java.applet.*;
import java.awt.*;

public class setFont extends Applet
{
	public void paint(Graphics g)	
	{
		Font font = new Font("Serif", Font.BOLD, 16);
		g.setFont(font);
		g.drawString("Hello, World!", 50, 50);

	}	
}
