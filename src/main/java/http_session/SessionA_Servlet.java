package http_session;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/sessionA")
public class SessionA_Servlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Integer id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		Long phone = Long.parseLong(req.getParameter("phone"));
		
		HttpSession session = req.getSession();
		
		User u = new User(id, email, email, phone);
		
		session.setAttribute("user", u);
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		
		
		

		pw.println("<h1><a href = 'session_view'>View Data</a></h1>");
		pw.println("<h1><a href = 'session_logout'>logout</a></h1>");
		
		
		
	}

}
