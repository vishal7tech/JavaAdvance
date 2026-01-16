import java.util.*;
import java.io.*;

class Inventory
{
	static DataInputStream din=new DataInputStream(System.in);
	static StringTokenizer st;

	public static void main(String args[])throws IOException
	{
		DataOutputStream dos=new DataOutputStream(new FileOutputStream("invent.txt"));
		System.out.println("Enter code number");
		st=new StringTokenizer(din.readLine());
		int code=Integer.parseInt(st.nextToken());
		
		System.out.println("Enter number of items");
		st=new StringTokenizer(din.readLine());
		int items=Integer.parseInt(st.nextToken());
		System.out.println("Enter Cost");

		st=new StringTokenizer(din.readLine());
		double cost=new Double(st.nextToken()).doubleValue();

		dos.writeInt(code);
		dos.writeInt(items);
		dos.writeDouble(cost);
		dos.close();

		DataInputStream dis=new DataInputStream(new FileInputStream("invent.txt"));

		int codeNumber=dis.readInt();
		int totalitems=dis.readInt();
		double itemcost=dis.readDouble();
		double totalcost=totalitems*itemcost;
		dis.close();

		System.out.println("");
		System.out.println("Code Number: "+codeNumber);
		System.out.println("itemcost: "+itemcost);
		System.out.println("totalitems: "+totalitems);
		System.out.println("totalcost: "+totalcost);
	}
}