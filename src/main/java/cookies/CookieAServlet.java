package cookies;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cookieA")

public class CookieAServlet extends HttpServlet  {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		Cookie c1 = new Cookie("name", name);
		Cookie c2 = new Cookie("email", email);
		Cookie c3 = new Cookie("phone", phone);
		
		
		resp.addCookie(c1);
		resp.addCookie(c2);
		resp.addCookie(c3);
		
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		pw.println("<h1> <a href= 'viewCookie'> ViewProfile</a> </h1>");
		pw.println("<h1> <a href= 'cookieslogout'>Logout</a> </h1>");
	}

}
