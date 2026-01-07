package in.sp.backend;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStudent")
public class UpdateServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		
		String name = req.getParameter("name");
		String course = req.getParameter("course");
		int marks = Integer.parseInt(req.getParameter("marks"));
		int id = Integer.parseInt(req.getParameter("id"));
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/deep_db", "root", "Deep@2003");
			
			String sql = "UPDATE students SET name=?, course=?, marks=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, name);
			ps.setString(2, course);
			ps.setInt(3, marks);
			ps.setInt(4, id);
			
			int result = ps.executeUpdate();
			
			if (result > 0) {
                resp.getWriter().println("Record updated successfully");
            } else {
                resp.getWriter().println("Record not found");
            }
			
		} catch (Exception e) {
			e.printStackTrace(resp.getWriter());
		}
	}
}
