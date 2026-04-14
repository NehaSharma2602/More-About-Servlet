<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="calculator_with_jsp.jsp" method="post">
		Enter 1st number : <input type="number" name="num1"><br>
		Enter 2nd number : <input type="number" name="num2"><br>
	
		Enter your choice:
		<br> <input type="checkbox" name = "choices" value="add"> Addition<br>
						<input type="checkbox" name = "choices" value="sub"> Subtraction<br>
						<input type="checkbox" name = "choices" value="mul"> Multiplication<br>
						<input type="checkbox" name = "choices" value="div"> Division<br>
	<input type="submit">
	</form>
	
	<%
	String num1 = request.getParameter("num1");
	String num2 = request.getParameter("num2");
	String[] choices = request.getParameterValues("choices");
	
	
	if(num1 != null && num2 != null && choices != null){
		Double n1 = Double.parseDouble(request.getParameter("num1"));
		Double n2 = Double.parseDouble(request.getParameter("num2"));
		
		
		for(String s : choices){
			if(s.equals("add") ){
				out.print("Addition of " + num1 + " and " + num2 + " = " + (n1+n2) + "<br>" );
				
			}
			
			
			if(s.equals("sub")){
				out.print("Substraction of " + num1 + " and " + num2 + " = " + (n1-n2) + "<br>" );
				
			}
			if(s.equals("mul")){
				out.print("Multiplication of " + num1 + " and " + num2 + " = " + (n1*n2) + "<br>" );
				
			}
			if(s.equals("div")){
				out.print("Division of " + num1 + " and " + num2 + " = " + (n1/n2) + "<br>" );
				
			}
			
		}
	}
	
	%>

</body>
</html>