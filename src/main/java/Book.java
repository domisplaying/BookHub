import java.util.ArrayList;
import java.util.List;

public class Book {

	public Book(String bookName,String description ,int quantity,int price,String author,String category) {
		super();
		this.bookName = bookName;
		this.description = description;
		this.quantity = quantity;
		this.price = price;
		this.author = author;
		this.category = category;
	}
	
	private ArrayList<Book> books = new ArrayList<>();
	private int capacity;
	
	public Book() {
		this.capacity = 30;
	}
	
	public Book(int capacity) {
		this.capacity = capacity;
	}
	
	public List<Book> getBooks() {
		return books;
	}
	
	public void addBook(Book book) {
		if(books.size() != capacity) {
			books.remove(book);
		} 
	}
	

	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	protected String bookName;
	protected String description;
	protected int quantity;
	protected int price;
	protected String author;
	protected String category;

	
}
