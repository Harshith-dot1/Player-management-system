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

@WebServlet("/updateuser")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		String mobile = request.getParameter("mobile"); // Unique identifier
		long mob=Long.parseLong(mobile);
	    try {
	        Class.forName("oracle.jdbc.driver.OracleDriver");
	        Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "root");
	        PreparedStatement stmt = connection.prepareStatement("select * from user_info where mobile=?");
	        stmt.setLong(1, mob);
	        ResultSet rs=stmt.executeQuery();
	        if(rs.next()) {
	        	String name=rs.getString("name");
	        	String pass=rs.getString("password");
	        	long m=rs.getLong("mobile");
	        	String email=rs.getString("email");
	        	out.println("<html>");
	        	out.println("<form action=updateuser1 method=post>");
	        	out.println("name:<input type=text name=name value="+name+"><br>");
	        	out.println("password:<input type=password name=password value="+pass+"><br>");
	        	out.println("mobile:<input type=text name=mobile value="+m+"><br>");
	        	out.println("email:<input type=email name=email value="+email+"><br>");
	        	out.println("<input type='submit' value='updateuser1'>");
	        	out.println("</form>");
	        	out.println("</html>");
	        }
	        
	        connection.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	        response.getWriter().println("Error while updating user: " + e.getMessage());
	    }
	}

}
