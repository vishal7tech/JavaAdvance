import java.applet.*;
import java.awt.*;

public class clearRect extends Applet
{
	public void paint(Graphics g)
	{
        g.drawRect(10,10,50,50);
	//g.fillRect(10, 10, 50, 50);
	//setBackground(Color.RED);
        g.clearRect(10,10,50,50);
	}	
}
