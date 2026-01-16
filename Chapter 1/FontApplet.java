import java.applet.Applet;
import java.awt.*;

public class FontApplet extends Applet
{
	public void paint(Graphics graphics)
	{
		Font font=graphics.getFont();
		String fontName=font.getName();
		String fontFamily=font.getFamily();
		int size=font.getSize();
		int style=font.getStyle();
		String messege="Font Family:"+fontName;
		messege+=",Font:"+fontFamily;
		messege+=",Font Size:"+size+",Font Style:";
		
		if((style & Font.BOLD)==Font.BOLD)
		messege+="BOLD";
		
		if((style & Font.ITALIC)==Font.ITALIC)
		messege+="italic";

		graphics.drawString(messege,14,36);
	}
}