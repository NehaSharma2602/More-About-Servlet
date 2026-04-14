package sendRedirect;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/redirect")

public class SendRedirectServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String choice = req.getParameter("choice");
		
		if(choice.equals("index.jsp")) {
			resp.sendRedirect("index.jsp");
		}
		else if(choice.equals("instagram")) {
			resp.sendRedirect("https://www.instagram.com/");
		}
		else if(choice.equals("welcome.html")) {
			resp.sendRedirect("welcome.html");
		}
		else if(choice.equals("greeting")) {
			resp.sendRedirect("greeting");
		}
		
	}
}
