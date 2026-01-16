import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class ScrollbarDemo extends Applet implements AdjustmentListener,MouseMotionListener
{
	String msg="";
	Scrollbar ver,hor;
	public void init()
	{
		int w=Integer.parseInt(getParameter("WIDTH"));
		int h=Integer.parseInt(getParameter("HEIGHT"));
		
		ver=new Scrollbar(Scrollbar.VERTICAL,0,1,0,h);
		hor=new Scrollbar(Scrollbar.HORIZONTAL,0,1,0,w);
		
		add(ver);
		add(hor);
	
		ver.addAdjustmentListener(this);
		hor.addAdjustmentListener(this);
	
		addMouseMotionListener(this);
	}
	
	public void adjustmentValueChanged(AdjustmentEvent ae)
	{
		repaint();
	}

	public void mouseDragged(MouseEvent me)
	{
		int x=me.getX();
		int y=me.getY();
		
		ver.setValue(y);
		hor.setValue(x);

		repaint();
	}

	public void mouseMoved(MouseEvent me)
	{
	}

	public void paint(Graphics g)
	{
		msg="Vertical:"+ver.getValue();
		msg+="Horizontal:"+hor.getValue();
		
		g.drawString(msg,10,100);
		g.drawString("*",hor.getValue(),ver.getValue());
	}
}