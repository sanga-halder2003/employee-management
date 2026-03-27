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

@WebServlet("/delete")

public class DeleteServlet extends HttpServlet 
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("loggedUserId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int eid = (int) session.getAttribute("loggedUserId");
        
        EmployeeService service = new EmployeeService();
        int delete = service.delete(eid);
        if(delete!=0)
        {
        		session.invalidate();
        		resp.getWriter().println("<h1>DATA GOT DELETED</h1>");
        }
        else
        		resp.getWriter().println("<h1>SESSION GOT EXPIRED!!</h1>");
	}
}
