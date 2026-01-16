import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Cookie_Example extends HttpServlet
{
	
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		Cookie fn=new Cookie("fn",request.getParameter("fn"));
		Cookie ln=new Cookie("fn",request.getParameter("ln"));
	
		fn.setMaxAge(60*60*24);
		ln.setMaxAge(60*60*24);

		response.addCookie(fn);
		response.addCookie(ln);

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();

		String title="Cookie_Example";
		String doctype="<!Cookie_Example>";

		out.println("<html><head><title>"+title+"</title></head>"+
		"<body bgcolor='lavender'>"+"<h1 align='center'>"+title+"</h1>\n"+
		"<center><ul><li>First Name:"+request.getParameter("Fn")+
		"&nbsp&nbsp&nbsp Last Name:"+request.getParameter("Ln")+
		"</ul></center></body></html>");
	}
}
		