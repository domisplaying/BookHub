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

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher; 
import java.sql.SQLException;

/**
 * Servlet implementation class ReviewServlet
 */
@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    private String jdbcURL = password.port_number;
	private String jdbcUsername = "root";
	private String jdbcPassword = password.my_password;
	
	private static final String INSERT_Book_SQL = "INSERT INTO books" + " (bookName,description, quantity, price,author,category) VALUES " +" (?, ?, ?,?, ?, ?);";
	private static final String SELECT_Book_BY_ID = "select bookName,description,quantity,price,author,category from books where bookName =?";
	private static final String SELECT_ALL_Book = "select * from books ";
	private static final String DELETE_Book_SQL = "delete from books where bookName = ?;";
	private static final String UPDATE_Book_SQL = "update books set bookName = ?,description= ?, quantity =?,price =?,author =?,category =? where bookName = ?;";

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

	/*
	 * private void listBook(HttpServletRequest request, HttpServletResponse
	 * response) throws SQLException, IOException, ServletException { List <Book>
	 * book = new ArrayList <>(); try (Connection connection = getConnection();
	 * PreparedStatement preparedStatement =
	 * connection.prepareStatement(SELECT_ALL_Book);) { ResultSet rs =
	 * preparedStatement.executeQuery(); while (rs.next()) { String bookName =
	 * rs.getString("bookName"); String description = rs.getString("description");
	 * String quantity = rs.getString("quantity"); String price =
	 * rs.getString("price"); String author = rs.getString("author"); String
	 * category = rs.getString("category"); book.add(new Book(bookName, description,
	 * quantity, price,author,category)); } } catch (SQLException e) {
	 * System.out.println("Problem with listBook method!");
	 * System.out.println(e.getMessage()); }
	 * 
	 * request.setAttribute("listBook", book);
	 * request.getRequestDispatcher("/all_books.jsp").forward(request, response); }
	 */
	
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
				int c2 = Integer.parseInt(c);
	            int d2 = Integer.parseInt(d);
				Class.forName("com.mysql.jdbc.Driver");
				Connection con = DriverManager.getConnection(
				password.port_number, "root", password.my_password);
				
				PreparedStatement ps = con.prepareStatement("insert into user_details values(?,?,?,?,?,?)");
				
				ps.setString(1, n);
				ps.setString(2, e);
				ps.setString(3, p);
				ps.setInt(4, c2);
				ps.setInt(5, d2);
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
		
		
		protected void deleteUser(HttpServletRequest request, HttpServletResponse response)
				throws SQLException, IOException {
				response.setContentType("text/html");
			
			PrintWriter out = response.getWriter();
			String n = request.getParameter("bookName");
			String p = request.getParameter("author");
			String e = request.getParameter("description");
			String c = request.getParameter("price");
			String d = request.getParameter ("quantity");
			String f  = request.getParameter("category");
				
				try (Connection connection = getConnection(); PreparedStatement statement =
				connection.prepareStatement(DELETE_Book_SQL);) {
					int c2 = Integer.parseInt(c);
		            int d2 = Integer.parseInt(d);
		            
				statement.setString(1, n);
				int i = statement.executeUpdate();
				}
			
				response.sendRedirect("http://localhost:8080/BookHub/checkout.jsp/BookServlet/dashboard");
				}


}

