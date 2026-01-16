import java.applet.*;
import java.awt.*;

public class drawPolygon extends Applet
{
	public void paint(Graphics g)
	{
		int xpoints[]={10,100,60,10};
		int ypoints[]={20,20,50,20};
		int n=xpoints.length;
		g.drawPolygon(xpoints,ypoints,n);
	}	
}
