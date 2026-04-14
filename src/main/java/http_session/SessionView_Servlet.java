package http_session;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/session_view")
public class SessionView_Servlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		
		User u = (User)session.getAttribute("user");
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		if(u != null) {
		pw.println("<h1>user data</h1>");
		pw.println("<h2>Id: "+ u.getId()+"</h2>");
		pw.println("<h2>Name: "+ u.getName()+"</h2>");
		pw.println("<h2>Email: "+ u.getEmail()+"</h2>");
		pw.println("<h2>Phone: "+ u.getPhone()+"</h2>");
		}
		else {
			pw.println("<h1>you have logged out</h1>");
		}
	}
}
