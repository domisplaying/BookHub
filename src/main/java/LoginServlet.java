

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
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		
		HttpSession session = request.getSession();
		
		Boolean success = false;
		
		String n = request.getParameter("loginUsername");
		
		String p = request.getParameter("loginPassword");
		
		PrintWriter writer = response.getWriter();
		writer.println("<h2>Username: " + n + "</h2>");
		writer.println("<h2>Password: " + p + "</h2>");
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection(
			password.port_number, "root", password.my_password);
			
			PreparedStatement ps = con.prepareStatement("select * from users_details where username = ? and password = ?");
			
			ps.setString(1, n);
			ps.setString(2, p);
			
			ResultSet rs = ps.executeQuery();
			
			if (!rs.next()) {
				System.out.println("Incorrect Username or password");
				success = false;
			} else {
				System.out.println(n);
				session.setAttribute("User_id", n);
				System.out.println("Exists: " + session.getAttribute("User_id"));
				success = true;
			}
			if (success == true) {
				System.out.println(n);
				session.setAttribute("User_id", n);
				writer.println("<h1 id='loginSuccessMessage'>" + "You have successfully logged in!" + "</h1>" + "<br> <a href='index.jsp'>Click here to return back to the main page</a>");
				writer.close();
			} else {
				writer.println("<h1>" + "Incorrect Username or password!" + "</h1>" + "<br> <a href='login.jsp'>Click here to login again</a>");
				writer.close();
			}
		}

		catch (Exception exception) {
			System.out.println(exception);
		}
		doGet(request, response);
	}

}
