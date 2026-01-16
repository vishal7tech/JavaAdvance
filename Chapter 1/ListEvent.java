import java.awt.Label;
import java.awt.Frame;
import java.awt.List;
import java.awt.AWTEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ActionEvent;

public class ListEvent
{	
	private HandleList list;
	private Label messageLabel;
	public ListEvent()
	{
		Frame frame=new Frame("AWT List Event");
		list=new HandleList();
		messageLabel=new Label();
		list.add("Burger");
		list.add("Pulses");
		list.add("Veggies");
		frame.add(list);
		frame.add(messageLabel);
		list.setBounds(30,30,90,120);
		messageLabel.setBounds(30,30,90,30);
		frame.setSize(400,350);
		frame.setVisible(true);
	}

	public static void main(String[] args)
	{
		new ListEvent();
	}
	class HandleList extends List
	{
		HandleList()
		{
			enableEvents(AWTEvent.ACTION_EVENT_MASK|AWTEvent.ITEM_EVENT_MASK);
		}
	
		protected void processActionEvent(ActionEvent event)
		{
			messageLabel.setText(list.getSelectedItem());
			super.processActionEvent(event);
		}
		protected void processItemEvent(ItemEvent e)
		{
			messageLabel.setText(list.getSelectedItem());
			super.processItemEvent(e);
		}
	}
}
