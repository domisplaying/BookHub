import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class ReviewServlet
 */
@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			response.setContentType("text/html");
			
			PrintWriter out = response.getWriter();
			
			String n = request.getParameter("bookName");
			String p = request.getParameter("author");
			String e = request.getParameter("description");
			String c = request.getParameter("price");
			String d = request.getParameter ("quantity");
			String f  = request.getParameter("category");
			
			
			try {
				Class.forName("com.mysql.jdbc.Driver");
				Connection con = DriverManager.getConnection(
				password.port_number, "root", password.my_password);
				
				PreparedStatement ps = con.prepareStatement("insert into user_details values(?,?,?,?,?,?)");
				
				ps.setString(1, n);
				ps.setString(2, e);
				ps.setString(3, p);
				ps.setString(4, c);
				ps.setString(5, d);
				ps.setString(6, f);
				
					
				int i = ps.executeUpdate();
				
				if (i > 0){
					PrintWriter writer = response.getWriter();
					writer.println("<h1>" + "You have added a book!" +
					"</h1>" + "<br> <a href='all_books.jsp'>");
					writer.close();
					}
				}
			catch (Exception exception) {
				System.out.println(exception);
				out.close();
				}
			doGet(request, response);
		}

}

