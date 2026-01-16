import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JScrollPaneDemo extends JApplet
{
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new BorderLayout());

		JPanel jp=new JPanel();
		jp.setLayout(new GridLayout(20,20));

		int b=0;
		for(int i=0;i<10;i++)
		{
			for(int j=0;j<10;j++)
			{
				jp.add(new Button("Button"+b));
				++b;
			}
		}

		int V=ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED;
		int H=ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED;
	
		JScrollPane jsp=new JScrollPane(jp,V,H);
		contpan.add(jsp,BorderLayout.CENTER);
	}
}