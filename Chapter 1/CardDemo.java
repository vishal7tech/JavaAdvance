import java.awt.Graphics;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class CardDemo extends Applet implements ActionListener,MouseListener
{
	Checkbox MBA,BCA;
	Panel subcards;
	CardLayout cardlo;
	Button pg,grad;
	
	public void init()
	{
		pg=new Button("Post Graduate");
		grad=new Button("Graduate");
		
		add(pg);
		add(grad);
	
		cardlo=new CardLayout();

		subcards=new Panel();
		subcards.setLayout(cardlo);
		
		MBA=new Checkbox("MBA");
		BCA=new Checkbox("BCA");
		
		Panel pgpan=new Panel();
		pgpan.add(MBA);

		Panel gradpan=new Panel();
		gradpan.add(BCA);	

		subcards.add(pgpan,"MASTER");
		subcards.add(gradpan,"GRADUATE");
		
		add(subcards);
		
		pg.addActionListener(this);
		grad.addActionListener(this);

		addMouseListener(this);
	}
	
	public void mousePressed(MouseEvent me)
	{}
	public void mouseExited(MouseEvent me)
	{}
	public void mouseEntered(MouseEvent me)
	{}
	public void mouseReleased(MouseEvent me)
	{}
	public void mouseClicked(MouseEvent me)
	{}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==pg)
		{
			cardlo.show(subcards,"MASTER");
		}
		else
		{
			cardlo.show(subcards,"GRADUATE");
		}
	}
}