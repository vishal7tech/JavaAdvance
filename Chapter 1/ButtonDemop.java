import java.applet.Applet;
import java.awt.Frame;
import java.awt.Button;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonDemop extends Applet implements ActionListener
{
	String msg="";
	Button YES,NO;
	public void init()
	{
		YES=new Button("YES");
		NO=new Button("NO");
		add(YES);
		add(NO);
		YES.addActionListener(this);
		NO.addActionListener(this);
	}
	public void actionPerformed(ActionEvent ae)
	{
		String str=ae.getActionCommand();
		if(str.equals("YES"))
		{
			msg="you pressed yes";
		}	
		else if(str.equals("NO"))
		{
			msg="you pressed No";
		}
		repaint();
	}

	public void paint(Graphics g)
	{
		g.drawString(msg,6,10);
	}

	public static void main(String args[])
	{
		new ButtonDemop();
	}
}