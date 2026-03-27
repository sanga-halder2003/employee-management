package EmployeeManagement.servlet;

import java.io.IOException;
import java.util.List;

import EmployeeManagement.entity.Employee;
import EmployeeManagement.service.EmployeeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class GetProfile extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("loggedUserId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int eid = (int) session.getAttribute("loggedUserId");

        EmployeeService service = new EmployeeService();
        Employee emp = service.getProfile(eid);

        req.setAttribute("emp", emp);
        req.getRequestDispatcher("profile.jsp").forward(req, resp);
    }
}

