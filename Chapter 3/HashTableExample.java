import java.util.Enumeration;
import java.util.Hashtable;

public class HashTableExample
{
	public static void main(String args[])
	{
		Hashtable ht=new Hashtable();
		ht.put("item4","Apple");
		ht.put("item3","Orange");
		ht.put("item2","Graphes");
		ht.put("item1","Pine");
		
		Enumeration e=ht.keys();
		
		while(e.hasMoreElements())
		{
			String str=(String)e.nextElement();
			System.out.println(ht.get(str));
		}
	}
}