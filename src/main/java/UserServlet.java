import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private String jdbcURL = "jdbc:mysql://localhost:3306/book_hub";
	private String jdbcUsername = "root";
	private String jdbcPassword = password.my_password;

	private static final String INSERT_USERS = "INSERT INTO user_details" + " (name, password, email) VALUES "
			+ " (?, ?, ?);";
	private static final String SELECT_USER_BY_ID = "select name,password,email from user_details where username =?";
	private static final String SELECT_ALL_USERS = "select * from user_details";
	private static final String DELETE_USERS_SQL = "delete from user_details where name = ?;";
	private static final String UPDATE_USERS_SQL = "update user_details set name = ?,password= ?, email =? where username = ?;";

	protected Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return connection;
	}

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UserServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getServletPath();
		try {
			switch (action) {
			case "/insert":
				break;
			case "/delete":
				break;
			case "/edit":
				break;
			case "/update":
				break;
			default:
				listUsers(request, response);
				break;
			}
		} catch (SQLException ex) {
			throw new ServletException(ex);
		}
		
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
		
	private void listUsers(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List <User> users = new ArrayList <>();
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_USERS);) {
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				System.out.println(rs);
				String name = rs.getString("username");
				String password = rs.getString("password");
				String email = rs.getString("email");
				users.add(new User(name, password, email));
				System.out.println("Where are u " + users);
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		request.setAttribute("listUsers", users);
		request.getRequestDispatcher("/pages/user_management.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
