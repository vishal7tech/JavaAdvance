import java.applet.Applet;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.Graphics;
import java.awt.Frame;
import java.awt.Checkbox;
import java.awt.FlowLayout;

public class FlowDemo extends Applet implements ItemListener
{
	String msg="";
	Checkbox win,mac;
	public void init()
	{
		setLayout(new FlowLayout(FlowLayout.LEFT));
		win=new Checkbox("Windows");
		mac=new Checkbox("Mac",null,true);
		add(win);
		add(mac);
		win.addItemListener(this);
		mac.addItemListener(this);
	}

	public void itemStateChanged(ItemEvent ie)
	{
		repaint();
	}

	public void paint(Graphics g)
	{
		msg="Current State:";
		g.drawString(msg,6,80);
		msg="Windows:"+win.getState();
		g.drawString(msg,6,120);
		msg="Mac:"+mac.getState();
		g.drawString(msg,6,140);
	}
}