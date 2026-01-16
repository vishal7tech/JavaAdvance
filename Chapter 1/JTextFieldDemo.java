import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JTextFieldDemo extends JApplet
{
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new FlowLayout());
		ImageIcon i1=new ImageIcon("Java-Logo.png");
		TextField t1=new TextField(15);
		contpan.add(t1);
	}
}