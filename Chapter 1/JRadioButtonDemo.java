import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JRadioButton;

/*<applet code="JRadioButtonDemo.class" width="500" height="500">
</applet>*/

public class JRadioButtonDemo extends JApplet implements ActionListener
{
	JTextField t1;
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new FlowLayout());

		JRadioButton b1=new JRadioButton("MALE");
		b1.addActionListener(this);
		contpan.add(b1);

		JRadioButton b2=new JRadioButton("FEMALE");
		b2.addActionListener(this);
		contpan.add(b2);

		t1=new JTextField(15);
		contpan.add(t1);

	}
	
	public void itemStateChanged(ItemEvent ie)
	{
		repaint();
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		t1.setText(ae.getActionCommand());
	}
}