package com.incapp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddUsingHttpServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		PrintWriter out=null; 
		try {
			out=res.getWriter();
			
			String s1=req.getParameter("num1");
			String s2=req.getParameter("num2");
			int n1=Integer.parseInt(s1);
			int n2=Integer.parseInt(s2);
			int n=n1+n2;
			
			out.print("<html>");
			out.print("<body>");
			out.print("<h1>Add Web App Using HttpServlet GET</h1>");
			out.print("<hr/>");
			out.print("<p>Sum: "+n+"</p>");
			out.print("</body>");
			out.print("</html>");
			out.close();
		}catch (Exception e) {
			out.print(e);
			out.close();
		}
	}
}
