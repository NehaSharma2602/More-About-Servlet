package generic_servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class StudentRegistrationServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Integer id = Integer.parseInt(req.getParameter("u_ID"));
		String name = req.getParameter("u_Name");
		Long phone = Long.parseLong(req.getParameter("u_phone"));
		String email = req.getParameter("u_email");
		String gender = req.getParameter("gender");
		String country = req.getParameter("country");
		
		// in form of array
		String[] skills = req.getParameterValues("skills");
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1> Student Data </h1>");
		pw.println("<h3> Student ID : " + id +"</h3>");
		pw.println("<h3> Student Name : " + name +"</h3>");
		pw.println("<h3> Student Phone : " + phone +"</h3>");
		pw.println("<h3> Student Email : " + email +"</h3>");
		pw.println("<h3> Gender : " + gender +"</h3>");
		pw.println("<h3> Country : " + country +"</h3>");
		
		for(String s : skills) {
			pw.println("<h3> Student Skills : " + s +"</h3>");
		}
		
		
	}
	
	

}
