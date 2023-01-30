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
@WebServlet("/GetReviewServlets")
public class GetReview extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private String jdbcURL = password.port_number;
	private String jdbcUsername = "root";
	private String jdbcPassword = password.my_password;

	private static final String SELECT_REVIEW_BY_ID = "select bookName, Review_txt, Review_rating, Date_posted from reviews where Review_id = ?;";
	private static final String SELECT_ALL_REVIEWS = "select * from reviews";
	private static final String SELECT_REVIEWS = "select * from reviews where User_id = ?;";
	private static final String DELETE_REVIEWS_SQL = "delete from reviews where Review_id = ?;";
	private static final String UPDATE_REVIEWS_SQL = "update reviews set User_id = ?,bookName= ?, Review_txt =?,Review_rating = ?,Date_posted = ? where Review_id = ?;";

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

	public GetReview(String jdbcURL, String jdbcUsername, String jdbcPassword) {
		super();
		this.jdbcURL = jdbcURL;
		this.jdbcUsername = jdbcUsername;
		this.jdbcPassword = jdbcPassword;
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
			case "/GetReviewsServlet/edit":
				showEditForm(request, response);
				break;
			case "/GetReviewsServlet/update":
				updateReview(request, response);
				break;
			case "/GetReviewsServlet/view":
				listReviews(request, response);
				break;
			}
		} catch (SQLException ex) {
			throw new ServletException(ex);
		}
		
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	
	private void listReviews(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List <Reviews> Review = new ArrayList <>();
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REVIEWS);) {
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String Username = rs.getString("User_id");
				String book = rs.getString("bookName");
				String review_txt = rs.getString("Review_txt");
				Integer rating = rs.getInt("Review_rating");
				String date = rs.getString("Date_posted");
				Integer review_id = rs.getInt("Review_id");
				Review.add(new Reviews(Username, book, review_txt, rating, review_id,date));
			}
		}
		catch (SQLException e) {
			System.out.println("Problem with listReviews method!");
			System.out.println(e.getMessage());
		}
		
		request.setAttribute("listReviews", Review);
		request.getRequestDispatcher("/user_management.jsp").forward(request, response);
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String name = request.getParameter("name");
		Reviews existingReview = new Reviews("", "", "", null, null, "") ;
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_REVIEW_BY_ID);) {
			preparedStatement.setString(1, name);
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String Username = rs.getString("User_id");
				String book = rs.getString("bookName");
				String review_txt = rs.getString("Review_txt");
				Integer rating = rs.getInt("Review_rating");
				String date = rs.getString("Date_posted");
				Integer review_id = rs.getInt("Review_id");
				existingReview = new Reviews(Username, book, review_txt, rating, review_id, date);
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		request.setAttribute("Review", existingReview);
		request.getRequestDispatcher("/userEdit.jsp").forward(request, response);
	}
	
	private void updateReview(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		String oriName = request.getParameter("oriName");
		String name = request.getParameter("adminUpdateName");
		String password = request.getParameter("adminUpdatePassword");
		String email = request.getParameter("adminUpdateEmail");
		
		try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(UPDATE_REVIEWS_SQL)) {
			statement.setString(1, name);
			statement.setString(2, password);
			statement.setString(3, email);
			statement.setString(4, oriName);
			
			int i = statement.executeUpdate();
			
			response.sendRedirect("http://localhost:8080/BookHub/UserServlet/dashboard");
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