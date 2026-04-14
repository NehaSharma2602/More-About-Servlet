package image_operations;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/find_prod")
public class FindProductServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id = Integer.parseInt(req.getParameter("id"));
	
	ProductDao dao = new ProductDao();
	
	Product prod = dao.findProductById(id);
	
	PrintWriter pw = resp.getWriter();
	
	RequestDispatcher rd = req.getRequestDispatcher("search_product.html");
	
	rd.include(req, resp);
	
	resp.setContentType("text/html");
	pw.println("<img src = 'prodImg?id="+id+"'height = '300' width='300'> <br>");
	pw.println("<h1> Product Name : "+prod.getName());
	pw.println("<h1> Product Price : "+prod.getPrice());
	pw.println("<h1> Product Rating : "+prod.getRating());
	
	}

}
