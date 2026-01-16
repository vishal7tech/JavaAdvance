import java.util.*;

public class algothimdemo
{
	public static void main(String args[])
	{
		LinkedList l=new LinkedList();
		l.add(new String("Java"));
		l.add(new String("is"));
		l.add(new String("platform"));
		l.add(new String("Independent"));
		
		Comparator r=Collections.reverseOrder();
		Collections.sort(l,r);
		
		Iterator iter=l.iterator();
		System.out.println("List sorted in reverse order");

		while(iter.hasNext())
	
		System.out.print(iter.next()+" ");
		Collections.shuffle(l);

		iter=l.iterator();

		System.out.println("\nList shuffled: ");
		while(iter.hasNext())

		System.out.println(iter.next()+" ");
		System.out.println();
		System.out.println("Minimum: "+Collections.min(l));
		System.out.println("Maximum: "+Collections.max(l));
	}
}