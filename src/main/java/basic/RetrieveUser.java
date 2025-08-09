package basic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/retrieveuser")
public class RetrieveUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String identifier = request.getParameter("identifier");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM user_info WHERE email = ? OR mobile = ?");
            stmt.setString(1, identifier);
            stmt.setString(2, identifier);
            ResultSet rs = stmt.executeQuery();
            PrintWriter out = response.getWriter();
            if (rs.next()) {
                out.println("<h1>User Details:</h1>");
                out.println("<p>Name: " + rs.getString("name") + "</p>");
                out.println("<p>Email: " + rs.getString("email") + "</p>");
                out.println("<p>Mobile: " + rs.getLong("mobile") + "</p>");
                out.println("<p>Password: " + rs.getString("password") + "</p>");
            } else {
                out.println("<h1>No user found with the given identifier!</h1>");
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while retrieving user details: " + e.getMessage());
        }
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String identifier = request.getParameter("identifier");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM user_info WHERE email = ? OR mobile = ?");
            stmt.setString(1, identifier);
            stmt.setString(2, identifier);
            ResultSet rs = stmt.executeQuery();
            PrintWriter out = response.getWriter();
            if (rs.next()) {
                out.println("<h1>User Details:</h1>");
                out.println("<p>Name: " + rs.getString("name") + "</p>");
                out.println("<p>Email: " + rs.getString("email") + "</p>");
                out.println("<p>Mobile: " + rs.getLong("mobile") + "</p>");
                out.println("<p>Password: " + rs.getString("password") + "</p>");
            } else {
                out.println("<h1>No user found with the given identifier!</h1>");
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while retrieving user details: " + e.getMessage());
        }
	}


}
