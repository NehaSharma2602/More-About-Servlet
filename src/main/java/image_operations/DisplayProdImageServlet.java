package image_operations;

import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/prodImage")
public class DisplayProdImageServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		ProductDao  dao = new ProductDao();
		
		Product prod = dao.findProductById(id);
		
		byte[] img = prod.getImage();
		
		resp.setContentType("image/jpeg");
		
		OutputStream os = resp.getOutputStream();
		
		os.write(img);
		os.close();
		
		
	}
	

}
