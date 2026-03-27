package EmployeeManagement.servlet;

import java.io.IOException;

import EmployeeManagement.entity.Employee;
import EmployeeManagement.service.EmployeeService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet
{
	private static final long serialVersionUID = 1L;
	 EmployeeService employeeService = new EmployeeService();
	 @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 String eidStr = req.getParameter("eid");
	        String name = req.getParameter("name");
	        String email = req.getParameter("email");
	        String password = req.getParameter("password");
	        String confirmPassword = req.getParameter("confirmPassword");
	        String ageStr = req.getParameter("age");
	        if (eidStr == null || eidStr.isEmpty() || name == null || name.isEmpty() || 
	                email == null || email.isEmpty() || password == null || password.isEmpty() || 
	                confirmPassword == null || confirmPassword.isEmpty() || ageStr == null || ageStr.isEmpty()) 
	        {

	                resp.getWriter().println("All fields are required!");
	                return;
	            }
	        if(!password.equals(confirmPassword))
	        {
	        		resp.getWriter().println("Passwords do not match!");
	        return;
	 }
	 int eid = 0;
	 int age = 0;
	 try {
         eid = Integer.parseInt(eidStr);
         age = Integer.parseInt(ageStr);
     } catch (NumberFormatException e) {
         resp.getWriter().println("Employee ID and Age must be valid numbers!");
         return;
     }
	 
	 Employee emp = new Employee();
	 emp.setEmp_id(eid);
	 emp.setName(name);
	 emp.setEmail(email);
	 emp.setPassword(password);
	 emp.setAge(age);
	 
	 int result = employeeService.save(emp);
	 if (result > 0) {
         resp.getWriter().println("<h1>Registration Successful!</h1>");
         resp.sendRedirect("login.jsp");
     } else {
         resp.getWriter().println("<h1>Registration Failed! Please try again.<h1>");
     }
  }
}
	 
