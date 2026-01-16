/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ACER
 */
public class Helloform extends HttpServlet
{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
		String title="Using Getmethod Example";
		out.println("<html><head><title>"+title+"</title></head>"+
			"<body bgcolor='red'>"+"<h1 align='center'>"+title+"</h1>\n"+
			"<center><ul><li>First Name:"+request.getParameter("Fn")+
			"&nbsp&nbsp&nbsp Last Name:"+request.getParameter("Ln")+
			"</ul></center></body></html>");
	}
}