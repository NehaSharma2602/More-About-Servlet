package project1.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import project1.dao.Userdao;
import project1.entities.UserA;

@WebServlet("/login")
public class Login_servlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		// Read data from form
        
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        Userdao dao = new Userdao();
        UserA u = dao.login(email, password);
		
//		pw.println("<h1>Hello, Welcome to this Webpage</h1>");
		
		
		if(u != null) {
			HttpSession session = req.getSession();
			session.setAttribute("user", u);
			
		}
		else {
			RequestDispatcher rd = req.getRequestDispatcher("userlogin.html");
			rd.include(req, resp);
			pw.println("invalid login or password");
			
		}
		
		
		
		
		pw.println("<h3><a href='profile'>View Profile</a></h3>");
		pw.println("<h3><a href='logout'>Logout</a></h3>");
		
		
		
	}
}
