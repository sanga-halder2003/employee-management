package EmployeeManagement.servlet;

import java.io.IOException;

import EmployeeManagement.entity.Employee;
import EmployeeManagement.service.EmployeeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServlet extends HttpServlet
{
    EmployeeService employeeservice = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || email.isEmpty() ||
            password == null || password.isEmpty()) {

            resp.getWriter().println("<h1>Email and Password are required!</h1>");
            return;
        }

        Employee emp = employeeservice.login(email, password);

        if (emp != null) {
            HttpSession session = req.getSession();
            session.setAttribute("loggedUserId", emp.getEmp_id());
            session.setAttribute("name", emp.getName());
            session.setAttribute("email", emp.getEmail());

            req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
        } else {
            resp.getWriter().println("<h1>Invalid User</h1>");
        }
    }
}
