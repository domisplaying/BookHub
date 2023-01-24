

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class ProfileServlet
 */
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private String jdbcURL = password.port_number;
	private String jdbcUsername = "root";
	private String jdbcPassword = password.my_password;
	
	private static final String SELECT_ALL_USERS = "select * from users_details";

	private static final String SELECT_USER = "select * from users_details where username = ?";
	private static final String DELETE_USERS_SQL = "delete from users_details where name = ?;";
	private static final String UPDATE_USERS_SQL = "update users_details set username = ?,password= ?, email =? where username = ?;";
	
	protected Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
		} catch (SQLException e) {
			System.out.println("Problem with connecting!");
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			System.out.println("Problem with connecting!");
			e.printStackTrace();
		}
		return connection;
	}
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getServletPath();
		System.out.println(action);
		try {
			switch (action) {
			case "/ProfileServlet/dashboard":
				showProfile(request, response);
				break;
			default: 
				showProfile(request, response);
				break;
			}
		} catch (SQLException ex) {
			throw new ServletException(ex);
		}
	
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	
	private void showProfile(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		
		List <User> user = new ArrayList <>();
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER);) {
			HttpSession session = request.getSession();
			//String user_id = (String) session.getAttribute("User_id");
			preparedStatement.setString(1, "Sariya");
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String name = rs.getString("username");
				String password = rs.getString("password");
				String email = rs.getString("email");
				user.add(new User(name, password, email));
			}
		}
		catch (SQLException e) {
			System.out.println("Problem with showProfile method!");
			System.out.println(e.getMessage());
		}
		request.setAttribute("myProfile", user);
		request.getRequestDispatcher("/my_profile.jsp").forward(request, response);
		
		/**
		List <User> users = new ArrayList <>();
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_USERS);) {
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String name = rs.getString("username");
				String password = rs.getString("password");
				String email = rs.getString("email");
				users.add(new User(name, password, email));
			}
		}
		catch (SQLException e) {
			System.out.println("Problem with listUsers method!");
			System.out.println(e.getMessage());
		}
		
		request.setAttribute("listUsers", users);
		request.getRequestDispatcher("/user_management.jsp").forward(request, response);
		**/
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
