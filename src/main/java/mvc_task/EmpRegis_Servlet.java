package mvc_task;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class EmpRegis_Servlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Integer id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		Long phone = Long.parseLong(req.getParameter("phone")); 
		String dob = req.getParameter("dob");
		String gender = req.getParameter("gender");
		String country = req.getParameter("country");
		String[] skills = req.getParameterValues("skills");
		
		Emp e = new Emp(id, name, email, phone, dob, gender, country, skills);
		
		RequestDispatcher rd = req.getRequestDispatcher("view_emp.jsp");
		
		req.setAttribute("employee", e);;
		rd.forward(req, resp);
		
		
	}
}
