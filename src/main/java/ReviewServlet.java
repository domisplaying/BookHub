import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

/**
 * Servlet implementation class ReviewServlet
 */
@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ReviewServlet() {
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
			
			HttpSession session = request.getSession();
			PrintWriter out = response.getWriter();
			Boolean success = false;
			
			String s = request.getParameter("userName");
			String b = request.getParameter("bookName");
			String n = request.getParameter("reviewTxt");
			String q = request.getParameter("reviewRating");
			String d = LocalDateTime.now().toString();
			
			try {
				Class.forName("com.mysql.jdbc.Driver");
				Connection con = DriverManager.getConnection(
				password.port_number, "root", password.my_password);
				
				PreparedStatement ps = con.prepareStatement("insert into reviews(User_id,bookName,Review_txt,Review_rating,Date_posted) values(?,?,?,?,?)");
				
				ps.setString(1, s);
				ps.setString(2, b);
				ps.setString(3, n);
				ps.setString(4, q);
				ps.setString(5, d);
				
				int i = ps.executeUpdate();
				PrintWriter writer = response.getWriter();
				if (i > 0){
					writer.println("<h1 id='reviewSuccessMessage'>" + "You have successfully posted a review!" +"</h1>" + "<br> <a href='index.jsp'>Click here to return back to the main page</a>");
					writer.close();
					}else {
						writer.println("<h1>" + "An error occured please try again!" + "</h1>" + "<br> <a href='reviews.jsp'>Click here to try again</a>");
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
