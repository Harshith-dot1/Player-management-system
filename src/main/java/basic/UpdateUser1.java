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

@WebServlet("/updateuser1")
public class UpdateUser1 extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");

            // Update user info based on mobile number
            PreparedStatement stmt = connection.prepareStatement("UPDATE user_info SET name=?, password=?, email=? WHERE mobile=?");
            stmt.setString(1, name);
            stmt.setString(2, password);
            stmt.setString(3, email);
            stmt.setLong(4, Long.parseLong(mobile));

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated == 1) {
                out.println("User details updated successfully!");
            } else {
                out.println("Error: No user found with the given mobile number.");
            }

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error while updating user: " + e.getMessage());
        }
    }
}
