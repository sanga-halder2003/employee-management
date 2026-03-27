<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
    body {
        font-family: Arial;
        background-color: #f2f2f2;
    }

    form {
        width: 350px;
        margin: 100px auto;
        background: white;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    input {
        width: 100%;
        padding: 8px;
        margin: 10px 0;
    }

    input[type="submit"] {
        background-color: #2196F3;
        color: white;
        border: none;
        cursor: pointer;
    }
</style>
</head>

<body>

<form action="login" method="post">
    <h2 style="text-align:center;">Login</h2>

    Email:
    <input type="text" name="email" required>

    Password:
    <input type="password" name="password" required>

    <input type="submit" value="Login">
</form>

</body>
</html>