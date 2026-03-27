<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("loggedUserId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String name = (String) session.getAttribute("name");
    String email = (String) session.getAttribute("email");
    int age = session.getAttribute("age") != null ? (int) session.getAttribute("age") : 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Profile</title>
</head>
<body>
<h2>Update Profile</h2>
<form action="update" method="post">
    Name: <input type="text" name="name" value="<%=name%>" required><br><br>
    Email: <input type="email" name="email" value="<%=email%>" required><br><br>
    Age: <input type="number" name="age" value="<%=age%>" required><br><br>
    <input type="submit" value="Update Profile">
</form>
</body>
</html>
