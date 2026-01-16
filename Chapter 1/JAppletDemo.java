import javax.swing.JApplet;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class JAppletDemo extends JApplet
{
	public void init()
	{
		JButton myButton=new JButton("Click me");
		myButton.addActionListener(event->
		{
			String message="Message in JOptionPane.";
			JOptionPane.showMessageDialog(null,message);
		});
		getContentPane().add(myButton);
	}
}