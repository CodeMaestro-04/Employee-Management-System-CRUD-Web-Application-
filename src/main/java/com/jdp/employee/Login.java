package com.jdp.employee;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Login")
public class Login extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("vikas");
		EntityManager em = emf.createEntityManager();
		
        // JPA Query for login
        String jpql = "SELECT e FROM Employee e WHERE e.email = :email AND e.password = :password";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        query.setParameter("email", email);
        query.setParameter("password", password);

        Employee emp = null;
        try {
            emp = query.getSingleResult();
        } catch (Exception e) {
            emp = null; 
        }
        
        resp.setContentType("text/html");
        
        if (emp != null) {
            //success
            resp.getWriter().println(
            "<html><head><style>"
            + "body { font-family: 'Segoe UI', Arial, sans-serif; background: linear-gradient(135deg, #e8f7ee 40%, #b8e3c8 100%); text-align: center; padding: 40px; }"
            + ".card { display: inline-block; background: #fff; border-radius: 14px; box-shadow: 0 6px 32px #00997e22; padding: 36px 38px; margin-top: 50px; min-width:340px; }"
            + ".success { color: #12b47c; font-size: 30px; font-weight: bold; margin-bottom: 8px; }"
            + ".welcome { color: #333; font-size: 19px; margin-top:14px; margin-bottom:3px; }"
            + ".checkmark { font-size: 52px; color: #12b47c; animation: popin 0.28s; }"
            + "@keyframes popin { 0% {transform: scale(0.5);} 80% {transform: scale(1.15);} 100% {transform: scale(1);} }"
            + "</style></head><body>"
            + "<div class='card'>"
            + "<div class='checkmark'>&#10004</div>" 
            + "<div class='success'>Login Successful!</div>"
            + "<div class='welcome'>Welcome, " + emp.getName() + "</div>"
            + "</div>"
            + "</body></html>"
            );
        } else {
            // failed
            resp.getWriter().println(
            "<html><head><style>"
            + "body { font-family: 'Segoe UI', Arial, sans-serif; background: linear-gradient(135deg, #fae3e3 30%, #fae1f3 100%); text-align: center; padding: 40px; }"
            + ".card { display: inline-block; background: #fff; border-radius: 14px; box-shadow: 0 6px 32px #cf191922; padding: 36px 38px; margin-top: 50px; min-width:340px; }"
            + ".error { color: #e33b45; font-size: 30px; font-weight: bold; margin-bottom: 8px; }"
            + ".hint { color: #555; font-size: 17px; margin-top:12px; line-height: 1.5; }"
            + ".crossmark { font-size: 52px; color: #e33b45; animation: shake 0.38s; }"
            + "@keyframes shake { 0%, 100% {transform: translateX(0);} 25% {transform: translateX(-7px);} 75% {transform: translateX(7px);} 50% {transform: translateX(-3px);} }"
            + "</style></head><body>"
            + "<div class='card'>"
            + "<div class='crossmark'>&#10006</div>" //unicode for cross
            + "<div class='error'>Login Failed!</div>"
            + "<div class='hint'>Please enter correct credentials.</div>"
            + "</div>"
            + "</body></html>"
            );
        


        }
		
	}
}
