
package calculator;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class My_Calculator extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		Double num1 = Double.parseDouble(req.getParameter("num1"));
		Double num2 = Double.parseDouble(req.getParameter("num2"));
		
		String[] choices = req.getParameterValues("choices");
		
		PrintWriter pw = res.getWriter();
		
		
		for(String s : choices) {
			if(s == "add") {
				pw.println("<h1>"+"The addition of " + num1 + "+" + num2 +"=" + (num1+num2) + "</h1");
			}
			if(s == "sub") {
				pw.println("<h1>"+"The subtarction of " + num1 + "-" + num2 +"=" + (num1-num2) + "</h1");
			}
			if(s == "mul") {
				pw.println("<h1>"+"The multiplication of " + num1 + "*" + num2 +"=" + (num1*num2) + "</h1");
			}
			if(s == "div") {
				pw.println("<h1>"+"The division of " + num1 + "/" + num2 +"=" + (num1/num2) + "</h1");
			}
		}
		
	}

}
