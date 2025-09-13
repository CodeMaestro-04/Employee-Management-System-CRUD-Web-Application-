package com.jdp.employee;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class DBconnection extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String Name = req.getParameter("name");
		int Age = Integer.parseInt(req.getParameter("age"));
		int Salary = Integer.parseInt(req.getParameter("salary"));
		String Email = req.getParameter("email");
		String Password = req.getParameter("password");
		
		int HouseNum = Integer.parseInt(req.getParameter("houseNumber"));
		String Street = req.getParameter("street");
		int Pincode = Integer.parseInt(req.getParameter("pincode"));
		String State = req.getParameter("state");
		String Country = req.getParameter("country");
		
		//Create Address Object
		Address add = new Address();
		add.setHouseNumber(HouseNum);
		add.setStreet(Street);
		add.setPincode(Pincode);
		add.setState(State);
		add.setCountry(Country);
		
		//Create Employee Object
		Employee emp = new Employee();
		emp.setName(Name);
		emp.setAge(Age);
		emp.setSalary(Salary);
		emp.setEmail(Email);
		emp.setPassword(Password);
		emp.setAdd(add);
		
		
		//Hibernate
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("vikas");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		System.out.println("Registration Completed");
		et.begin();
		em.persist(emp);
		et.commit();
		
		resp.setContentType("text/html");
		resp.getWriter().println("<div style='max-width:400px; margin:20px auto; padding:15px; border:1px solid #28a745; border-radius:8px; background:#d4edda; \r\n"
				+ "box-shadow:0 2px 5px rgba(0,0,0,0.1); font-family:Arial, sans-serif; color:#155724; text-align:center;'>\r\n"
				+ "  <h2>Employee Registration Successfull!</h2>\r\n"
				+ "</div>\r\n"
				+ "");

	}
}
