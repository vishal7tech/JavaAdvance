import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;
import javax.swing.JTextField;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class JPanelDemo
{
	private JPanelDemo()
	{
		JFrame jFrame=new JFrame("Swing Application");
		jFrame.setSize(300,125);
		jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	
		JLabel firstNameLabel=new JLabel("First Name");
		JLabel lastNameLabel=new JLabel("Last Name");

		JTextField firstNameField=new JTextField(10);
		JTextField lastNameField=new JTextField(10);
	
		firstNameLabel.setLabelFor(firstNameField);
		lastNameLabel.setLabelFor(lastNameField);

		JPanel jPanel=new JPanel();

		jPanel.setLayout(new GridLayout(3,2,5,5));
	
		jPanel.add(firstNameLabel);
		jPanel.add(lastNameLabel);
		

		jPanel.add(firstNameField);
		jPanel.add(lastNameField);

		jFrame.setContentPane(jPanel);
		jFrame.setVisible(true);

	}
	
	public static void main(String[] args)
	{
		new JPanelDemo();
	}
}
