import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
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
@WebServlet("/GetReview")
public class GetReview extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private String jdbcURL = "jdbc:mysql://localhost:3307/book_hub";
	private String jdbcUsername = "root";
	private String jdbcPassword = "password";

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

	public GetReview() {
		super();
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
			case "/GetReview/edit":
				showEditForm(request, response);
				break;
			case "/GetReview/update":
				updateReview(request, response);
				break;
			case "/GetReview":
				listReviews(request, response);
				break;
			case "/GetReview/delete":
				deleteReview(request, response);
				break;
			}
		} catch (SQLException ex) {
			throw new ServletException(ex);
		}
		
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	
	private void listReviews(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List <Reviews> Review = new ArrayList <>();
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REVIEWS);) {
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				System.out.print(rs.getInt("Review_id") + " " + rs.getString("User_id") + " " + rs.getString("bookName") + " " + rs.getString("Review_txt") + " " + rs.getInt("Review_rating") + " " + rs.getString("Date_posted"));
				Integer review_id = rs.getInt("Review_id");
				String Username = rs.getString("User_id");
				String book = rs.getString("bookName");
				String review_txt = rs.getString("Review_txt");
				Integer rating = rs.getInt("Review_rating");
				String date = rs.getString("Date_posted");
				Review.add(new Reviews(review_id, Username, book, review_txt, rating, date));
			}
		}
		catch (SQLException e) {
			System.out.println("Problem with listReviews method!");
			System.out.println(e.getMessage());
		}

		request.setAttribute("listReviews", Review);
		request.getRequestDispatcher("/reviews.jsp").forward(request, response);
	}
	
	private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		Integer Review_id = Integer.parseInt(request.getParameter("review_id"));
		Reviews existingReview = new Reviews(null, "", "", "", null, "") ;
		try (Connection connection = getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(SELECT_REVIEW_BY_ID);) {
			preparedStatement.setInt(1, Review_id);
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String Username = rs.getString("User_id");
				String book = rs.getString("bookName");
				String review_txt = rs.getString("Review_txt");
				Integer rating = rs.getInt("Review_rating");
				String date = rs.getString("Date_posted");
				Integer review_id = rs.getInt("Review_id");
				existingReview = new Reviews(review_id, Username, book, review_txt, rating, date);
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		request.setAttribute("Review", existingReview);
		request.getRequestDispatcher("/reviewEdit.jsp").forward(request, response);
	}
	
	private void updateReview(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		String oriName = request.getParameter("oriName");
		String Username = request.getParameter("adminUpdateUsername");
		String book = request.getParameter("adminUpdateBook");
		String review_txt = request.getParameter("adminUpdateText");
		Integer rating = Integer.parseInt(request.getParameter("adminUpdateRating"));
		String date = LocalDateTime.now().toString();
		Integer review_id = Integer.parseInt(request.getParameter("oriId"));
		
		try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(UPDATE_REVIEWS_SQL)) {
			statement.setString(1, Username);
			statement.setString(2, book);
			statement.setString(3, review_txt);
			statement.setInt(4, rating);
			statement.setString(5, date);
			
			int i = statement.executeUpdate();
			
			response.sendRedirect("http://localhost:8080/BookHub/GetReview");
		}
	}
	
	private void deleteReview(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
		Integer Review_id = Integer.parseInt(request.getParameter("review_id"));
		
		try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(DELETE_REVIEWS_SQL)) {
			statement.setInt(1, Review_id);
			int i = statement.executeUpdate();
			
			response.sendRedirect("http://localhost:8080/BookHub/GetReview");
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