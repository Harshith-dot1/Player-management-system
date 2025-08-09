package basic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteuser")
public class DeleteUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String identifier = request.getParameter("identifier");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "root");
            PreparedStatement stmt = connection.prepareStatement("DELETE FROM user_info WHERE email = ? OR mobile = ?");
            stmt.setString(1, identifier);
            stmt.setString(2, identifier);
            int rowsDeleted = stmt.executeUpdate();
            PrintWriter out = response.getWriter();
            if (rowsDeleted > 0) {
                out.println("<h1>User deleted successfully!</h1>");
            } else {
                out.println("<h1>No user found with the given identifier.</h1>");
            }

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error while deleting user: " + e.getMessage());
        }
	}

}
