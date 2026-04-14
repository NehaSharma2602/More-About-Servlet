package project1.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import http_session.User;
import project1.entities.UserA;

@WebServlet("/profile")
public class Profile_servlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
		
		
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		
		if(session != null && session.getAttribute("user") != null) {
			resp.sendRedirect("userlogin.html");
            return;
		}
		UserA u = (UserA) session.getAttribute("user");
		pw.println("<h1>user data</h1>");
		pw.println("<h2>Name: "+ u.getName()+"</h2>");
		pw.println("<h2>Email: "+ u.getEmail()+"</h2>");
		pw.println("<h2>Phone: "+ u.getPhone()+"</h2>");
		pw.println("<h2>UserName: "+ u.getUsername()+"</h2>");
		pw.println("<h1><a href='logout'>Logout</a></h1>");
	}
}
