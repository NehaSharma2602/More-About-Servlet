<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<form action="demo2.jsp" method="post">
			Id: <input type="text" name="id"><br><br>
			Name: <input type="text" name="name"><br><br>
			Percentage: <input type="number" name="percentage"><br><br>
			<input type="submit"><br>
		</form>
		<hr>
		<br>
		<br>
		
		
		<%
			String id = request.getParameter("id");
			String name = request.getParameter("name");
			String percentage = request.getParameter("percentage");
			
			
			if(id != null && name != null && percentage != null){
				out.print("Student id: " + id +"<br>");
				out.print("Student name: " + name +"<br>");
				out.print("Student percentage: " + percentage +"<br>");
				
				double perc = Double.parseDouble(percentage);
				
				if(perc > 35){
					out.print("Result of " + name + " is Passed"+"<br>");
				}
				else{
					out.print("Result of " + name + " is Failed"+"<br>");
				}
			}
			
			
		
		
		
		
		%>

</body>
</html>