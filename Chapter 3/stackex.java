import java.util.*;
public class stackex
{
	public static void main(String args[])
	{
		Stack st=new Stack();
	
		st.push("JAVA");
		st.push("Latest");
		st.push("Edition");
		st.push("-fifth");

		System.out.println("the element in stack: "+st);
		System.out.println("the element at the top: "+st.peek());
		System.out.println("the element poped out of the stack: "+st.pop());
		System.out.println("the element in a stack after pop out an element: "+st);
		System.out.println("the result of searching: "+st.search("Latest"));
	}
}