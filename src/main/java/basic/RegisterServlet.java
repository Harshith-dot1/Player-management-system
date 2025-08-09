package basic;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registerservlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("uname");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");
        try {
            // Database connection
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");
            PreparedStatement stmt = connection.prepareStatement("insert into user_info (name, password, mobile, email) values(?,?,?,?)");
            stmt.setString(1, name);
            stmt.setString(2, password);
            stmt.setString(3, mobile);
            stmt.setString(4, email);
            int n = stmt.executeUpdate();
            if (n == 1) {
                response.getWriter().println("Registration successful!");
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error during registration: " + e.getMessage());
        }
	}
}