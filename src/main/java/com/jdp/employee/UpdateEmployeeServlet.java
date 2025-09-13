package com.jdp.employee;

import java.io.IOException;
import javax.persistence.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateEmployee")
public class UpdateEmployeeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int empid = Integer.parseInt(req.getParameter("empid"));

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vikas");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Employee emp = em.find(Employee.class, empid);

        resp.setContentType("text/html");
        if (emp != null) {
            et.begin();
            
            if (req.getParameter("name") != null)
                emp.setName(req.getParameter("name"));
            
            String ageParam = req.getParameter("age");
            if (ageParam != null && !ageParam.trim().isEmpty())
                emp.setAge(Integer.parseInt(ageParam.trim()));
            
            String salaryParam = req.getParameter("salary");
            if (salaryParam != null && !salaryParam.trim().isEmpty())
                emp.setSalary(Integer.parseInt(salaryParam.trim()));
            
            if (req.getParameter("email") != null)
                emp.setEmail(req.getParameter("email"));
            
            if (req.getParameter("password") != null)
                emp.setPassword(req.getParameter("password"));
            
            et.commit();
            
            resp.getWriter().println("<div style='max-width:400px; margin:20px auto; padding:15px; border:1px solid #28a745; border-radius:8px; background:#d4edda; box-shadow:0 2px 5px rgba(0,0,0,0.1); font-family:Arial, sans-serif; color:#155724; text-align:center;'>" +
                    "<h2>Employee Updated Successfully!</h2>" +
                    "</div>");
        } else {
            resp.getWriter().println( "<div style='max-width:400px; margin:20px auto; padding:15px; border:1px solid #dc3545; border-radius:8px; background:#f8d7da; box-shadow:0 2px 5px rgba(0,0,0,0.1); font-family:Arial, sans-serif; color:#721c24; text-align:center;'>" +
                    "<h2>Employee Not Found!</h2>" +
                    "</div>");
        }

    }
}
