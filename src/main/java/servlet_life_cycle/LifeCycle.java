package servlet_life_cycle;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/lifecycle")
public class LifeCycle extends GenericServlet{
	
	static String v1 = "static variable";
	
	public static void staticMethod() {
		System.out.println("static method");
	}
	
	static {
		System.out.println("static initilizer");
		System.out.println(v1);
		staticMethod();
	}
	
	
	String v2 = "non-static varible";
	
	public LifeCycle(){
		System.out.println("object is created and consturcture is called");
	}
	
	
	{
		System.out.println("non-static initilizer");
		System.out.println(v2);
	}
	
	public void init() throws ServletException {
		System.out.println("Executde");
	}
	


	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("Server");
	}
	
	
	

}
