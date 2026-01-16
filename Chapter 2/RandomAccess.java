import java.io.*;

class RandomAccess
{
	public static void main(String args[])
	{
		RandomAccessFile rFile;
	
		try
		{
			rFile=new RandomAccessFile("city.txt","rw");
			rFile.seek(rFile.length());

			rFile.writeBytes("MUMBAI\n");
			rFile.close();
		}

		catch(Exception ioe)
		{
			System.out.println(ioe);
		}
	}
}