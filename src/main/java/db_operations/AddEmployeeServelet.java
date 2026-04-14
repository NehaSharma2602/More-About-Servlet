package db_operations;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/add_emp")

public class AddEmployeeServelet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String name = req.getParameter("e_name");
		String email = req.getParameter("e_email");
		Long phone = Long.parseLong(req.getParameter("e_phone"));
		String doj = req.getParameter("e_doj");
		String department = req.getParameter("deparatmant");
		String gender = req.getParameter("gender");
		String[] skills = req.getParameterValues("skills");
		
		Employee emp = new Employee(name, email,phone, Date.valueOf(doj), gender, department,skills );
		
		EmployeeDao dao = new EmployeeDao();
		
		boolean result = dao.addEmployee(emp);
		
		PrintWriter pw = res.getWriter();
		
		res.setContentType("text/html");
		
		if(result) {
			pw.println("<h1>employee is added</h1>");
		}
		else {
			pw.println("<h1>failed to add employee</h1>");
		}
	}

}
