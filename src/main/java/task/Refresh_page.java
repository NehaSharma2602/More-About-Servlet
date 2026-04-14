package task;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/refresh")
public class Refresh_page extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		Integer count = 0 ;
		
		Cookie[] cookies = req.getCookies();
	 	
	 	if(cookies !=null ) {
	 		for(Cookie c : cookies) {
	 			if (c.getName().equals("refresh")) {
                    count = Integer.parseInt(c.getValue());
                }
	 		}
	 	}
	 	count++;
	 	
	 	if(count == 1) {
	 		pw.println("<h1>hello first time user</h1>");
	 	}
	 	else {
	 		pw.println("<h1> Welcome you have visited this webpage" + count +"times </h1>");
	 	}
	 	 Cookie refresh = new Cookie("refresh", Integer.toString(count));
	     resp.addCookie(refresh);
		
		
		pw.println("<h2> <a href= 'refresh'>Refresh</a> </h2>");
		pw.println("<h2> <a href= 'reset'>Reset</a> </h2>");
		
		
		
	}

}
