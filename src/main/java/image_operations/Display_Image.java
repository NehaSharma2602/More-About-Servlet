package image_operations;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/display_image")
@MultipartConfig


public class Display_Image extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		Part part = req.getPart("image");
		
		InputStream is = part.getInputStream();
		byte[] image = is.readAllBytes();
		
		resp.setContentType("image/jpeg");
		
		OutputStream os = resp.getOutputStream();
		os.write(image);
		os.close();
		
		
	}
	
	

}
