package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.UserDAO;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        
        System.out.println("EMAIL FROM FORM = [" + email + "]");
        System.out.println("PASSWORD FROM FORM = [" + password + "]");


        System.out.println("EMAIL: " + email);
        System.out.println("PASSWORD: " + password);

        UserDAO dao = new UserDAO();
        


        if (dao.validateUser(email, password)) {
            HttpSession session = req.getSession();
            session.setAttribute("email", email);
            resp.sendRedirect("welcome.jsp");
        } else {
            resp.getWriter().println("Invalid Credentials");
        }
    }
}
