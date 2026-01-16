import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DisplayHeader extends HttpServlet
{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
		String doctype="<doctype html public\"-//w3c//dtd html 4.0"+"transitional//en\">\n";
		String title="HTTP EXAMPLE";
		
		out.println(doctype+"<html>\n"+"<head><title>"+title+"</title></head>"+
		"<body>\n"+"<h1 align='center'>"+title+"</h1>"+"<table width='\100%\'border='1' align='center'>"+
		"<tr><th>Header Name</th><th>Header values</th></tr>");
	
		Enumeration HeaderNames=request.getHeaderNames();
		while(HeaderNames.hasMoreElements())
		{
			String Pn=(String)HeaderNames.nextElement();
			out.println("<tr><td>"+Pn+"</td>\n");
			String Pv=request.getHeader(Pn);
			out.println("<td>"+Pv+"</td></tr>\n");
		}
		out.println("</table>\n</body></html>");
	}
}