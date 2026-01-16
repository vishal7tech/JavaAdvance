import java.applet.*;
import java.awt.Graphics;
import java.awt.Frame;
import java.awt.Checkbox;
import java.awt.Label;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class CheckDemo1 extends Applet implements ItemListener

{
	String msg="";
	private Checkbox MBA,BBA;
	
	public void init()
	{
		MBA=new Checkbox("MBA",true);
		BBA=new Checkbox("BBA");
		add(MBA);
		add(BBA);
		MBA.addItemListener(this);
		BBA.addItemListener(this);
	}

	public void itemStateChanged(ItemEvent ie)
	{
		repaint();
	}

	public void paint(Graphics g)
	{
		msg="Current State";
		g.drawString(msg,10,80);
		msg="MBA"+MBA.getState();
		g.drawString(msg,10,100);
		msg="BBA"+BBA.getState();
		g.drawString(msg,10,120);
	}
}