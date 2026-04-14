package task;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reset")
public class Reset_Count extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		Cookie[] cookies = req.getCookies();
		for(Cookie c : cookies) {
 			if (c.getName().equals("refresh")) {
                c.setMaxAge(0);
                resp.addCookie(c);
            }
 		}
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		pw.println("you have reset it ");
		pw.println("<h2> <a href= 'refresh'>Refresh</a> </h2>");
	}
}
