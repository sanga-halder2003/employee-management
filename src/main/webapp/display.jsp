<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="EmployeeManagement.entity.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
<style>
    table {
        border-collapse: collapse;
        margin: auto;
        width: 80%;
    }
    th, td {
        border: 1px solid black;
        padding: 10px;
        text-align: center;
    }
    th {
        background-color: #f2f2f2;
    }
</style>
</head>
<body>

<h2 align="center">Employee Details</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Password</th>
        <th>Age</th>
    </tr>

<%
    List<Employee> list = (List<Employee>) request.getAttribute("list");

    if (list != null) {
        for (Employee e : list) {
%>
    <tr>
        <td><%= e.getEmp_id() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getEmail() %></td>
        <td><%for(int i=0;i<e.getPassword().length();i++){
        			out.print("*");
    				} %></td>
        <td><%= e.getAge() %></td>
    </tr>
<%
        }
    }
%>

</table>

</body>
</html>
