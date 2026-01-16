import java.awt.*;
import java.awt.event.*;
import java.awt.Graphics;
import java.applet.*;

class sampleFrame extends Frame implements MouseListener,MouseMotionListener
{
	String Msg="";
	int mouse_x=0;
	int mouse_y=0;
	int mov_x=0;
	int mov_y=0;
	
	sampleFrame(String title)
	{
		super(title);
		addMouseListener(this);
		addMouseMotionListener(this);
		
		MyWindowAdapter ada=new MyWindowAdapter(this);
		addWindowListener(ada);
	}
	
	public void mouseMoved(MouseEvent me)
	{
		mov_x=me.getX();
		mov_y=me.getY();
		mouse_x=70;
		mouse_y=100;
		//Msg="Move";
		repaint();
	}

	public void mouseClicked(MouseEvent me)
	{
		mouse_x=10;
		mouse_y=100;
		Msg="Clicked";
		repaint();
	}

	public void mouseReleased(MouseEvent me)
	{
		mouse_x=me.getX();
		mouse_y=me.getY();
		Msg="Released";
		repaint();
	}

	public void mouseEntered(MouseEvent me)
	{
		mouse_x=70;
		mouse_y=100;
		Msg="Mouse just entered";
		repaint();
	}

	public void mousePressed(MouseEvent me)
	{
		mouse_x=me.getX();
		mouse_y=me.getY();
		Msg="Pressed";	
		repaint();
	}
	
	public void mouseDragged(MouseEvent me)
	{
		mov_x=me.getX();
		mov_y=me.getY();
		mouse_x=me.getX();
		mouse_y=me.getY();
		Msg="Dragging";	
		repaint();
	}

	public void mouseExited(MouseEvent me)
	{
		mouse_x=me.getX();
		mouse_y=me.getY();
		Msg="Exited";	
		repaint();
	}

	public void paint(Graphics g)
	{
		g.drawString(Msg,mouse_x,mouse_y);
		g.drawString("Mouse at"+mov_x+","+mov_y,10,60);
	}
}

class MyWindowAdapter extends WindowAdapter
{
	sampleFrame s;
	public MyWindowAdapter(sampleFrame a)
	{
		s=a;
	}
	
	public void windowClosing(WindowEvent we)
	{
		s.setVisible(false);
	}
}

public class AppletWindow extends Applet
{
	sampleFrame s;
	
	public void init()
	{
		s=new sampleFrame("A Frame window");
		s.setSize(550,220);
		s.setVisible(true);
	}

	public void start()
	{
		s.setVisible(true);
	}
	
	public void stop()	
	{
		s.setVisible(false);
	}

	public void paint(Graphics g)
	{
		g.drawString("This is Applet",10,40);
	}
}