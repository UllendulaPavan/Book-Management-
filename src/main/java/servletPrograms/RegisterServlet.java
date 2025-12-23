package servletPrograms;

import java.io.IOException;

import Beans.AdminBean;
import DAO.RegisterDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    	  
    	AdminBean ab =new AdminBean();
    	ab.setName(req.getParameter("name"));
    	ab.setPass(req.getParameter("pass"));
    	ab.setfName(req.getParameter("fname"));
    	ab.setlName(req.getParameter("lname"));
    	ab.setMail(req.getParameter("mail"));
    	ab.setPhone(Long.parseLong(req.getParameter("phone")));
    	
    	int k=new RegisterDAO().insert(ab);
    	if(k>0) {
    		req.setAttribute("msg", "Registration done Successfully.");
    		RequestDispatcher rd =req.getRequestDispatcher("Reg_request.jsp");
    		rd.forward(req, res);
    	}
    	
    	
    }
} 
