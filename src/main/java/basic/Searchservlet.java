package basic;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/searchservlet")
public class Searchservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String query = request.getParameter("query");
        
        if (query != null && !query.trim().isEmpty()) {
            response.sendRedirect("https://www.google.com/search?q=" + query);
        } else {
            response.getWriter().println("Please enter a valid search term.");
        }
	}

}
