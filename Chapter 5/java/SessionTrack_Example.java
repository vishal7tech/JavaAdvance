import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SessionTrack_Example extends HttpServlet
{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		HttpSession s=request.getSession(true);
		Date Ct=new Date(s.getCreationTime());
		Date Lat=new Date(s.getLastAccessedTime());
		Integer Vc=new Integer(0);
		String Vck=new String("VC");
		String UID=new String("SCI");
		String USER_ID=new String("Anil");

		if(s.isNew())
		{
			s.setAttribute(UID,USER_ID);
		}
		else
		{
			Vc=(Integer)s.getAttribute(Vck);
			Vc=Vc+1;
			USER_ID=(String)s.getAttribute(Vck);
		}
		s.setAttribute(Vck,Vc);
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
		String Title="Session Information";
		String DocType="<!Session Information>";

		out.println(DocType+"<html><head><title>"+Title+"</title></head>"+
                        "<body bgcolor='magenta'>"+
                        "<h1 align='center'>"+Title+"</h1>\n"+
                        "<ul>"+
                        "<li>ID:"+s.getId()+
                        "<li>Creation 		Time: "+Ct+
                        "<li>Time of last access: "+Lat+ 
                        "<li>USER_ID: "+USER_ID+ "<li>UID : "
                                + ""+UID+"<li>Number of visits:"+Vc+
                        "</ul></body></html>");
	}
}
