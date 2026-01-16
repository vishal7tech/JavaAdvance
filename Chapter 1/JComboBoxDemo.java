import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/*<applet code="JComboBoxDemo.class" width="500" height="500">
</applet>*/

public class JComboBoxDemo extends JApplet implements ItemListener
{
	JLabel l1;
	ImageIcon i1,i2;
	
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new FlowLayout());

		JComboBox jcb=new JComboBox();
		jcb.addItem("Java-Logo");
		jcb.addItem("python logo");	
		jcb.addItemListener(this);

		contpan.add(jcb);
		l1=new JLabel(new ImageIcon("Java-Logo.jpg"));
		contpan.add(l1);
	}
	
	public void itemStateChanged(ItemEvent ie)
	{
		String s=(String)ie.getItem();
		l1.setIcon(new ImageIcon(s+".jpg"));
	}
}
