<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%!

static String v1 = "static member";

public static String staticM(){
	return "this is a static method";
}

String v2 = "non-static method";

String nonstaticM(){
	return "this is a non static method";
}

%>

<%

out.print("<h1>"+v1+"</h1>");
out.print(v2);
out.print(staticM());
out.print(nonstaticM());



%>
<hr>

<%=v1%>
<%=v2%>
<%= nonstaticM() %>
<%= staticM() %>

</body>
</html>