package cookies;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/set")
public class SetCookies extends HttpServlet {

 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String s1 = request.getParameter("book1");
		String s2 = request.getParameter("book2");
		String s3 = request.getParameter("book3");
		
		// Adding cookies from browser to client system.
		if(s1!= null)
		{
			Cookie c1 = new Cookie("bookOne" , s1);
			c1.setMaxAge(10);
			response.addCookie(c1);
		}
		if(s2 != null)
		{
			Cookie c2 = new Cookie("bookTwo" , s2);
			response.addCookie(c2);			
		}
		if(s3 != null)
		{
			Cookie c3 = new Cookie("bookThree" , s3);
			response.addCookie(c3);
		}
		
		PrintWriter pw = response.getWriter();
		pw.println("<html><body bgcolor=yellow text=green><center>");
		pw.println("<h1>Your books are added to Card </h1>");
		pw.println("<a href=get >Next Page</a>");
		pw.println("</center></body></html>");
	}

}
