import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import static java.util.Calendar.*;

public class Time_Example extends HttpServlet
{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		response.setIntHeader("Time_Example",5);
		Calendar cal=new GregorianCalendar();
		String am_pm;
		int Hour=cal.get(Calendar.HOUR);
		int Minute=cal.get(Calendar.MINUTE);
		int Seconds=cal.get(Calendar.SECOND);
		int b=cal.get(Calendar.AM_PM);
		if(b==0)
			am_pm="AM";
		else
			am_pm="PM";

		
		String Ct=Hour+":"+Minute+":"+Seconds+" "+am_pm;
		PrintWriter out=response.getWriter();
		String Title="Refresh Manually";
		String Doctype="<doctype html public \"-//w3c//dtd html 4.0"+"transitional//en\">\n";
		
		out.println("<!DOCTYPE html>\n"+"<head><title>"+Title+"</title></head>\n"+
			"<body><h1 align=\"center\">"+Title+"</h1>\n"+
			"<P>Current Time is:"+Ct+"</P>\n");
	}
}