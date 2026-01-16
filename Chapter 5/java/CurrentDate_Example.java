import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CurrentDate_Example extends HttpServlet
{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
		String Title="Current Date & Time";
		Date date=new Date();
		String Doctype="<!Doctype Date & Time>";

		out.println(Doctype+"<html><head><title>"+
                        Title+"</title></head>"+
                                "<body bgcolor='orange'>"+
                                "<h1 align='center'>"+Title+"</h1>\n" +
			"<h2>"+date.toString()+"</h2>"+"</body></html>");
	}
}