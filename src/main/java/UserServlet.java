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
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private String jdbcURL = password.port_number;
	private String jdbcUsername = "root";
	private String jdbcPassword = password.my_password;

	private static final String INSERT_USERS = "INSERT INTO users_details" + " (name, password, email) VALUES "
			+ " (?, ?, ?);";
	private static final String SELECT_USER_BY_ID = "select username, password, email from users_details where username = ?";
	private static final String SELECT_ALL_USERS = "select * from users_details";
	private static final String SELECT_USER = "select * from users_details where username = ? and password = ?";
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
		System.out.println(action);
		try {
			switch (action) {
			case "/UserServlet/edit":
				showEditForm(request, response);
				break;
			case "/UserServlet/update":
				updateUser(request, response);
				break;
			case "/UserServlet/dashboard":
				listUsers(request, response);
				break;
			
			case "/UserServlet/login":
				loginUser(request, response);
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
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String name = request.getParameter("name");
		User existingUser = new User("", "", "");
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER_BY_ID);) {
			preparedStatement.setString(1, name);
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				name = rs.getString("username");
				String password = rs.getString("password");
				String email = rs.getString("email");
				existingUser = new User(name, password, email);
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		request.setAttribute("user", existingUser);
		request.getRequestDispatcher("/userEdit.jsp").forward(request, response);
	}
	
	private void updateUser(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		String oriName = request.getParameter("oriName");
		String name = request.getParameter("adminUpdateName");
		String password = request.getParameter("adminUpdatePassword");
		String email = request.getParameter("adminUpdateEmail");
		
		try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(UPDATE_USERS_SQL)) {
			statement.setString(1, name);
			statement.setString(2, password);
			statement.setString(3, email);
			statement.setString(4, oriName);
			
			int i = statement.executeUpdate();
			
			response.sendRedirect("http://localhost:8080/BookHub/UserServlet/dashboard");
		}
	}
	
	
	private void loginUser(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		String action = request.getServletPath();
		System.out.println(action);
		HttpSession session = request.getSession();
		String username = request.getParameter("loginUsername");
		String password = request.getParameter("loginpassword");
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER);) {
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);

			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				session.setAttribute("User_id", username);
			}
			
			response.sendRedirect("http://localhost:8080/BookHub/");
		}
		catch (SQLException e) {
			System.out.println("Problem with loginUser method!");
			System.out.println(e.getMessage());
		}
		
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
