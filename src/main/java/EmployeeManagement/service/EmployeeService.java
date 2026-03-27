package EmployeeManagement.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import EmployeeManagement.entity.Employee;



public class EmployeeService 
{
	private static String url = "jdbc:postgresql://localhost:5432/company";
	private static String user = "postgres";
	private static String pswd = "123";
	private static Connection con;
	static
	{
		try
		{
			Class.forName("org.postgresql.Driver");
			
			con = DriverManager.getConnection(url, user, pswd);
			
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	public int save(Employee e)
	{
		int res = 0;
		String sql = "INSERT into employee values(?,?,?,?,?)";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, e.getEmp_id());
			pstm.setString(2, e.getName());
			pstm.setString(3, e.getEmail());
			pstm.setString(4, e.getPassword());
			pstm.setInt(5, e.getAge());
			res = pstm.executeUpdate();
		} catch (SQLException e1) {
			
			e1.printStackTrace();
		}
		return res;
	}
	
	public Employee login(String email, String password)
	{
	    Employee emp = null;
	    String sql = "SELECT * FROM employee WHERE email = ? AND password = ?";

	    try (PreparedStatement pstm = con.prepareStatement(sql)) {

	        pstm.setString(1, email);
	        pstm.setString(2, password);
	        ResultSet rs = pstm.executeQuery();

	        if (rs.next()) {
	            emp = new Employee();
	            emp.setEmp_id(rs.getInt("emp_id"));
	            emp.setName(rs.getString("name"));
	            emp.setEmail(rs.getString("email"));
	            emp.setPassword(rs.getString("password"));
	            emp.setAge(rs.getInt("age"));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return emp;
	}

	public List<Employee> getAll()
	{
		String sql = "SELECT * from employee";
		List<Employee> list = new ArrayList<Employee>();
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			ResultSet rs = pstm.executeQuery();
			while(rs.next())
			{
				list.add(new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),
						rs.getString(4),rs.getInt(5)));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	
	public Employee getProfile(int id)
	{
	    Employee emp = null;

	    String sql = "SELECT * FROM employee WHERE emp_id = ?";

	    try (PreparedStatement pstm = con.prepareStatement(sql)) {

	        pstm.setInt(1, id);
	        ResultSet rs = pstm.executeQuery();

	        if (rs.next()) {
	            emp = new Employee();
	            emp.setEmp_id(rs.getInt("emp_id"));
	            emp.setName(rs.getString("name"));
	            emp.setEmail(rs.getString("email"));
	            emp.setPassword(rs.getString("password"));
	            emp.setAge(rs.getInt("age"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return emp;
	}
	
	public int updateProfile(int id, String name, String email, int age)
	{
	    int res = 0;
	    String sql = "UPDATE employee SET name = ?, email = ?, age = ? WHERE emp_id = ?";

	    try
	    {
	        PreparedStatement pstm = con.prepareStatement(sql);
	        pstm.setString(1, name);
	        pstm.setString(2, email);
	        pstm.setInt(3, age);
	        pstm.setInt(4, id);

	        res = pstm.executeUpdate();
	    }
	    catch (SQLException e)
	    {
	        e.printStackTrace();
	    }

	    return res;
	}

	
	
	
	
	
	
	
	
	
	
	
	public int delete(int id)
	{
		int res = 0;
		String sql = "DELETE from employee where emp_id = ?";
		
		try
		{
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			res = pstm.executeUpdate();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		return res;
	}

}

