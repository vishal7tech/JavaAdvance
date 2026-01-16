import javax.swing.JFrame;
import javax.swing.WindowConstants;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeSelectionModel;
import javax.swing.JTree;

public class JTreeDemo
{
	public JTreeDemo()
	{
		JFrame jFrame=new JFrame("Swing Application");
		jFrame.setSize(300,125);
		jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

		DefaultMutableTreeNode topNode=new DefaultMutableTreeNode("McGrawHill Education");
		DefaultMutableTreeNode bookOne=new DefaultMutableTreeNode("C++");
		DefaultMutableTreeNode bookTwo=new DefaultMutableTreeNode("Java");
		DefaultMutableTreeNode bookThree=new DefaultMutableTreeNode("Python");

		topNode.add(bookOne);
		topNode.add(bookTwo);
		topNode.add(bookThree);

		JTree mainTree=new JTree(topNode);

		mainTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
	
		jFrame.setContentPane(mainTree);
		jFrame.setVisible(true);
	}
	
	public static void main(String args[])
	{
		new JTreeDemo();
	}
}

		