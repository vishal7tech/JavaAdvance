import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JCheckBoxDemo extends JApplet implements ItemListener
{
	JTextField t1;
	JCheckBox cb;
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new FlowLayout());
		ImageIcon nor=new ImageIcon("Java-Logo.png");
		cb=new JCheckBox("JAVA",nor);
		cb.addItemListener(this);
		contpan.add(cb);
		t1=new JTextField(15);
		contpan.add(t1);
	}

	public void itemStateChanged(ItemEvent ie)
	{
		JCheckBox cd=(JCheckBox)ie.getItem();
		t1.setText(cb.getText());
	}
}