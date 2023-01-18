
public class Book {

	public Book(String bookName,String description ,Number quantity,Number price,String author,String category) {
		super();
		this.bookName = bookName;
		this.description = description;
		this.quantity = quantity;
		this.price = price;
		this.author = author;
		this.category = category;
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
	public Number getQuantity() {
		return quantity;
	}
	public void setQuantity(Number quantity) {
		this.quantity = quantity;
	}
	public Number getPrice() {
		return price;
	}
	public void setPrice(Number price) {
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
	protected Number quantity;
	protected Number price;
	protected String author;
	protected String category;
	
}
