package image_operations;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/add_prod")
@MultipartConfig

public class AddProductController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Part part = req.getPart("img");
		
		InputStream is = req.getInputStream();
		
		String name = req.getParameter("name");
		Double rating = Double.parseDouble(req.getParameter("rating"));
		Double price = Double.parseDouble(req.getParameter("price"));
		
		Product prod = new Product(name, price, rating, null);
		ProductDao dao = new ProductDao();
		
		boolean result = dao.addProduct(prod, is);
		
		is.close();
		
		PrintWriter pw = resp.getWriter();
		
		resp.setContentType("text/html");
		
		if(result) {
			pw.println("product added");
		}
		else{
			pw.println(" unable to add product");
		}
	}

	
	

	
}
