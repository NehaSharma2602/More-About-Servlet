package http_session;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/session_logout")

public class SessionLoggedOut_servlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		//destroy session
		session.invalidate();
		
		PrintWriter pw = resp.getWriter();
		
		resp.setContentType("text/html");
//		pw.println("<h1>logged out</h1>");
		pw.println("<h1><a href = 'session_view'>View data</a></h1>");
	}
}
