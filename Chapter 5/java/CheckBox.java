import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CheckBox extends HttpServlet
{
	public void doPost(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
		String title="Reading Checkbox Data";
		out.println("<html><head><title>"+title+"</title></head>"+
			"<body bgcolor='yellow'>"+"<h1 align='center'>"+title+"</h1>\n"+
			"<center><ul><li>MATHS:"+request.getParameter("MATHS")+
			"&nbsp&nbsp&nbsp PHYSICS:"+request.getParameter("PHYSICS")+
			"</li></ul></center></body></html>");
	}
}
