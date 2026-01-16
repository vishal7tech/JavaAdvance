import java.applet.Applet;
import java.awt.*;
import java.awt.TextArea;

public class TextDemo extends Applet
{
	public void init()
	{
		String val="Welcome to Disney World";
		TextArea a1=new TextArea(val,10,40);
		add(a1);
	}
}