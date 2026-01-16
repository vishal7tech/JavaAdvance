import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class TextDemo1 extends Applet implements ActionListener
{
	TextField name,pass;
	public void init()
	{
		Label n=new Label("Name",Label.RIGHT);
		Label p=new Label("Password",Label.RIGHT);
		
		name=new TextField(12);
		pass=new TextField(10);
		
		add(name);
		add(n);
		add(pass);
		add(p);
		
		name.addActionListener(this);
		pass.addActionListener(this);

	}
	public void actionPerformed(ActionEvent ae)
	{
		repaint();
	}

	public void paint(Graphics g)
	{
		g.drawString("Name:"+name.getText(),10,50);
		g.drawString("Selected Text:"+name.getSelectedText(),10,70);
		g.drawString("Password:"+pass.getText(),10,90);
	}
}