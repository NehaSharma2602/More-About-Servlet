package project1.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import project1.dao.Userdao;
import project1.entities.UserA;


@WebServlet("/registration")
public class Registration_servlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		// Read data from form
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        Long phone = Long.parseLong(req.getParameter("phone"));
        String username = req.getParameter("username");
        
        Userdao dao = new Userdao();
        if (dao.checkUsernameExist(username)) {
            pw.println("<h1>'Already registered! Please login.'</h1>");
            resp.sendRedirect("userlogin.html");
            return;
        }

        UserA u = new UserA(name, email, password, phone, username);
        

        if (dao.insert(u)) {
        	pw.println("<h1>'Registered successfull! Please login.'</h1>");
            resp.sendRedirect("userlogin.html");
        } else {
            resp.getWriter().println("Failed to register!");
        }
	}
}
