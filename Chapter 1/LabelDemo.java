import java.awt.Label;
import java.awt.Frame;

public class LabelDemo
{
	public LabelDemo()
	{
		Frame frame=new Frame("AWT LabelS");
		Label firstLabel=new Label("First Label");
		firstLabel.setBounds(10,40,160,30);
		Label secondLabel=new Label("Second Label");
		secondLabel.setBounds(10,90,160,30);
		frame.add(firstLabel);
		frame.add(secondLabel);
		frame.setSize(400,150);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public static void main(String args[])
	{
		new LabelDemo();
	}
}