package com.incapp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class AddUsingGeneric extends GenericServlet {

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		
		PrintWriter  out =null;
		try {
			int n = 0;
			out = arg1.getWriter();
			String s1 =arg0.getParameter("num1");
			String s2 =arg0.getParameter("num2");
			int n1 = Integer.parseInt(s1);
			int n2 = Integer.parseInt(s2);
			n = n1 + n2;
			
			out.print("<html>");
			out.print("<body>");
			out.print("<h1>Add Web App</h1>");
			out.print("<hr>");
			out.print("<p>Sum: "+ n +"</p>");
			out.print("</body>");
			out.print("</html>");
			
		} catch (Exception e) {
			
			out.print(e);
		}
		
	}

}
