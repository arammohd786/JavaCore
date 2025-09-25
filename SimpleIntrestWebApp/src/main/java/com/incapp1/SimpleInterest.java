package com.incapp1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SimpleInterest
 */
@WebServlet("/si")
public class SimpleInterest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SimpleInterest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=null;
		try {
			out=response.getWriter();
			
			int p=Integer.parseInt(request.getParameter("p"));
			double r=Double.parseDouble(request.getParameter("r"));
			int t=Integer.parseInt(request.getParameter("t"));
			double si=p*r*t/100.0;
			
			out.print("<html>");
			out.print("<body>");
			out.print("<h1>Welcome to my SI App</h1>");
			out.print("<hr/>");
			out.print("<p>Simple Interest: "+si+"</p>");
			out.print("</body>");
			out.print("</html>");
			
		}catch (Exception e) {
			out.print(e);
		}
	}

}