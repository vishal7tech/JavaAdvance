import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class JTabbedPaneDemo
{
	public JTabbedPaneDemo()
	{
		JFrame jFrame=new JFrame("Swing Application");
		jFrame.setSize(300,125);
		jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);	

		JTabbedPane tabbedPane=new JTabbedPane();
		
		JPanel jPanel1=new JPanel(new GridLayout(3,2,5,5));
		JPanel jPanel2=new JPanel(new GridLayout(3,2,5,5));
		JPanel jPanel3=new JPanel(new GridLayout(3,2,5,5));
		JPanel jPanel4=new JPanel(new GridLayout(3,2,5,5));

		tabbedPane.addTab("Panel 1",jPanel1);
		tabbedPane.setMnemonicAt(0,KeyEvent.VK_1);
		tabbedPane.addTab("Panel 2",jPanel2);
		tabbedPane.setMnemonicAt(1,KeyEvent.VK_1);
		tabbedPane.addTab("Panel 3",jPanel3);
		tabbedPane.setMnemonicAt(2,KeyEvent.VK_1);
		tabbedPane.addTab("Panel 4",jPanel4);
		tabbedPane.setMnemonicAt(3,KeyEvent.VK_1);

		jFrame.setContentPane(tabbedPane);
		jFrame.setVisible(true);
	}

	public static void main(String[] args)
	{
		new JTabbedPaneDemo();
	}
}