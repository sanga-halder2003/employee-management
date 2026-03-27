<%@ page import="EmployeeManagement.entity.Employee" %>

<%
Employee e = (Employee) request.getAttribute("emp");
%>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #eef2f3, #dfe9f3);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    table {
        border-collapse: collapse;
        width: 420px;
        background-color: #ffffff;
        box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);
        border-radius: 12px;
        overflow: hidden;
    }

    th {
        background-color: #4a90e2;
        color: white;
        padding: 14px;
        font-size: 18px;
        text-align: center;
    }

    td {
        padding: 12px;
        font-size: 16px;
        text-align: center;
        color: #333;
    }

    tr:nth-child(even) td {
        background-color: #f5f8fc;
    }

    tr:hover td {
        background-color: #eef4ff;
        transition: 0.3s;
    }
</style>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Password</th>
    <th>Age</th>
</tr>

<tr>
    <td><%= e.getEmp_id() %></td>
    <td><%= e.getName() %></td>
    <td><%= e.getEmail() %></td>
    <td>******</td>
    <td><%= e.getAge() %></td>
</tr>
</table>
