package cookies;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/get")
public class GetCookies extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Cookie[] c = request.getCookies();
		PrintWriter pw = response.getWriter();
		pw.println("<html><body bgcolor=green text=yellow>");
		pw.println("<h1><u>Selected Books</u></h1>");
		for(Cookie c2 : c)
		{
			pw.println(c2.getValue()+"<br>");
		}
		pw.println("</body></html>");
	}

}
