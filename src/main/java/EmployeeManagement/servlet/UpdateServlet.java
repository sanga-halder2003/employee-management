package EmployeeManagement.servlet;

import java.io.IOException;

import EmployeeManagement.service.EmployeeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUserId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int id = (int) session.getAttribute("loggedUserId");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        int age = Integer.parseInt(req.getParameter("age"));

        EmployeeService service = new EmployeeService();
        int result = service.updateProfile(id, name, email, age);

        if (result > 0) {
            // Update session attributes
            session.setAttribute("name", name);
            session.setAttribute("email", email);
            session.setAttribute("age", age);

            resp.sendRedirect("dashboard.jsp?msg=success");
        } else {
            resp.sendRedirect("dashboard.jsp?msg=failed");
        }
    }
}
