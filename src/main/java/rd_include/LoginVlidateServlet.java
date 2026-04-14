package rd_include;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login-post")

public class LoginVlidateServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		PrintWriter pw = resp.getWriter();
		
		// make request dispatcher to get the html and js file in response
		// here we are passing the name of the file whereas for using forward(), we were passing the anotation/url of previous servlet
		RequestDispatcher rd = req.getRequestDispatcher("rd_include.html");
		
		if(email.equals("user@gmail.com") && password.equals("user1234")) {
			rd.include(req, resp);
			pw.println("login successfull");
		}
		else{
			rd.include(req, resp);
			pw.println("login failed");
		}
		
	}

}
