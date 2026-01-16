import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JButtonDemo extends JApplet implements ActionListener
{
	JTextField t1;
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new FlowLayout());
		ImageIcon i1=new ImageIcon("C:/Users/ACER/Desktop/Advance java/Java-Logo.png");
		JButton b1=new JButton("Hello",i1);
		b1.addActionListener(this);
		contpan.add(b1);
		t1=new JTextField(15);
		contpan.add(t1);
	}
	public void actionPerformed(ActionEvent ae)
	{
		t1.setText(ae.getActionCommand());
	}
}
		