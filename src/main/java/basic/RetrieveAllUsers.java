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

@WebServlet("/retrieveallusers")
public class RetrieveAllUsers extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM user_info");
            ResultSet rs = stmt.executeQuery();

            PrintWriter out = response.getWriter();
            out.println("<h1>All Users:</h1>");
            out.println("<table border='1'>");
            out.println("<tr><th>Name</th><th>Email</th><th>Mobile</th><th>Password</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("mobile") + "</td>");
                out.println("<td>" + rs.getString("Password") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while retrieving users: " + e.getMessage());
        }
	}

}
