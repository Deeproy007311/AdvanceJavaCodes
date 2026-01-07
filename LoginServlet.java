package in.sp.backend;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		
		String uname = req.getParameter("username");
        String pass = req.getParameter("password");
        
        if(uname.equals("admin") && pass.equals("1234")) {
            resp.getWriter().println("<h3>Login Successful. Welcome " + uname + "</h3>");
        } else {
            resp.getWriter().println("<h3>Invalid Username or Password</h3>");
        }
	}
}
