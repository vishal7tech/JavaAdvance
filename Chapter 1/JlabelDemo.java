import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JlabelDemo extends JApplet
{
	public void init()
	{
		Container contpan=getContentPane();
		ImageIcon i1=new ImageIcon("Java-Logo.png");
		
		//Image img=i1.getImage().getScaledInstance(100,100,Image.SCALE_SMOOTH);
		//ImageIcon reziedIcon=new ImageIcon(img);

		JLabel l1=new JLabel("HELLO",i1,JLabel.CENTER);
		contpan.add(l1);
	}
}