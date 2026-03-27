<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    String name = (String) session.getAttribute("name");

    if (name == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<style>
    body {
        margin: 0;
        height: 100vh;
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #667eea, #764ba2);
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .dashboard {
        background-color: #ffffff;
        padding: 40px;
        border-radius: 15px;
        width: 350px;
        text-align: center;
        box-shadow: 0 15px 30px rgba(0, 0, 0, 0.25);
    }

    h2 {
        margin-bottom: 10px;
        color: #333;
    }

    p {
        color: #666;
        margin-bottom: 25px;
    }

    input[type="submit"], button {
        width: 100%;
        padding: 12px;
        font-size: 15px;
        border: none;
        border-radius: 8px;
        cursor: pointer;
        background-color: #667eea;
        color: white;
        transition: 0.3s;
    }

    input[type="submit"]:hover, button:hover {
        background-color: #5a67d8;
    }

    form {
        margin-bottom: 12px;
    }

    .delete button {
        background-color: #e53e3e;
    }

    .delete button:hover {
        background-color: #c53030;
    }

    .logout input[type="submit"] {
        background-color: #2d3748;
    }

    .logout input[type="submit"]:hover {
        background-color: #1a202c;
    }
</style>
</head>

<body>

<div class="dashboard">
    <h2>Welcome, <%= name %></h2>
    <p>You have successfully logged in.</p>

    <form action="profile" method="get">
        <input type="submit" value="PROFILE">
    </form>

    <form action="update" method="post">
        <input type="submit" value="UPDATE">
    </form>

    <form action="delete" method="post" class="delete"
          onsubmit="return confirm('Are you sure you want to delete your account?');">
        <button type="submit">DELETE ACCOUNT</button>
    </form>

    <form action="logout" method="get" class="logout">
        <input type="submit" value="LOGOUT">
    </form>
</div>

</body>
</html>
