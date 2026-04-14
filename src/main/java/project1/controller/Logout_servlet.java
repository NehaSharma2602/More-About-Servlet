package project1.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class Logout_servlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		//destroy session
		session.invalidate();
		
		PrintWriter pw = resp.getWriter();
		
		resp.setContentType("text/html");
		pw.println("<h1>logged out</h1>");
		
		
		resp.sendRedirect("userlogin.html");
	}
}
