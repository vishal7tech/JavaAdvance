import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JTableDemo extends JApplet
{
	public void init()
	{
		Container contpan=getContentPane();
		contpan.setLayout(new BorderLayout());

		final String[]colheads={"Name","Roll No","Per"};

		final Object[][]data={{"ABC","101","40.50"},{"XYZ","102","50.50"},{"PQR","103","40.80"}};
		
		JTable table=new JTable(data,colheads);

		int V=ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED;
		int H=ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED;
	
		JScrollPane jsp=new JScrollPane(table,V,H);
		contpan.add(jsp,BorderLayout.CENTER);
	}
}