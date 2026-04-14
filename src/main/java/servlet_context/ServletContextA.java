package servlet_context;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/contextA")
public class ServletContextA extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		ServletContext context = req.getServletContext();
		
		String id = context.getInitParameter("s_id");
		String name = context.getInitParameter("s_name");
		String perc = context.getInitParameter("s_perc");
		
		PrintWriter pw = resp.getWriter();
		
		pw.println("s_id: "+ id);
		pw.println("s_name: "+ name);
		pw.println("s_perc: "+ perc);
		
		context.setAttribute("msg", "hello this is a msg");
		
		Emp emp = new Emp(102,"rahul",4000);
		
		context.setAttribute("emp", emp);
		
	}
}
