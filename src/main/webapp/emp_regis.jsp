<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="view" method="post">
	
	Id: <input type="number" name="id"> <br>
	Name: <input type="text" name="name"><br>
	Email: <input type="email" name="email"><br>
	Phone: <input type="tel" name="phone"><br>
	Date of birth: <input type="date" name="dob"><br>
	Gender: <br>
	<input type="radio" name="gender" value="female">Female
	<input type="radio" name="gender" value="male">Male
	<input type="radio" name="gender" value="others">Others
	<br>
	Country: 
	<select name= "country">
		<option value="India">India
		<option value="China">China
		<option value="USA">USA
	</select><br>
	Skills: <br>
	<input type="checkbox" name="skills" value="java">Java
	<input type="checkbox" name="skills" value="Ad_java">Ad Java
	<input type="checkbox" name="skills" value="SQL">SQL
	<br>
	
	<input type="submit">
	
	
	
	
	
	
	</form>

</body>
</html>