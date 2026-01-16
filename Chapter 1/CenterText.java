import java.applet.*;
import java.awt.*;
import java.awt.Graphics;

public class CenterText extends Applet
{
	Font f;
	public void init()
	{
		Font f=new Font("Dialog",Font.PLAIN,12);
		setFont(f);
	
	}

	public void paint(Graphics g)
	{
		Dimension d=this.getSize();
		drawCenterstring(("This is Centered text"),d.width,d.height,g);
	}
	
	public void drawCenterstring(String s,int w,int h,Graphics g)
	{
		FontMetrics fm=g.getFontMetrics();
		int x=(w-fm.stringWidth(s))/2;
		int y=(fm.getAscent()+fm.getDescent()+fm.getAscent())/2;
		g.drawString(s,x,y);
	}
}