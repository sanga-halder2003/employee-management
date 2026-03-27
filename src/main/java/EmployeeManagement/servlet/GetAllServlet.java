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

@WebServlet("/display")
public class GetAllServlet extends HttpServlet 
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeService service = new EmployeeService();
		
		List<Employee> list = service.getAll();
		req.setAttribute("list", list);
		 //System.out.println("Employee List Size: " + list.size());
        req.getRequestDispatcher("display.jsp").forward(req, resp);
	}
}
