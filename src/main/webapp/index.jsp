<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: Arial;
        text-align: center;
        margin-top: 100px;
    }

    .btn {
        padding: 12px 25px;
        font-size: 16px;
        margin: 10px;
        cursor: pointer;
    }
</style>
</head>
<body>
	<h1>Welcome to Employee Management System</h1>

<form action="login.jsp" method="get">
    <input type="submit" value="Sign In" class="btn">
</form>

<form action="register.jsp" method="get">
    <input type="submit" value="Sign Up" class="btn">
</form>
<form action="display" method="get">
<input type = "submit" value="Get All" class="btn">
</form>
</body>
</html>