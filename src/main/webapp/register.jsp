<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Page</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
    }

    h1 {
        text-align: center;
        color: #333;
    }

    form {
        background-color: #fff;
        width: 400px;
        margin: 50px auto;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    input[type="text"],
    input[type="email"],
    input[type="password"],
    input[type="number"] {
        width: 100%;
        padding: 8px;
        margin-top: 5px;
        box-sizing: border-box;
    }

    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background-color: #4CAF50;
        border: none;
        color: white;
        font-size: 16px;
        cursor: pointer;
        border-radius: 4px;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
    }
</style>
</head>
<body>
<h1>REGISTER YOURSELF!</h1>
<form action="register" method="post">
EMPLOYEE ID: <input type="text" name="eid"><br><br>
Name: <input type="text" name="name"><br><br>
EMAIL: <input type="text" name="email"><br><br>
PASSWORD: <input type="password" name="password"><br><br>
CONFIRM PASSWORD: <input type="password" name="confirmPassword"><br><br>
AGE: <input type="text" name="age"><br><br>
<input type="submit" value="REGISTER">
</form>

</body>
</html>