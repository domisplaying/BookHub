import java.util.ArrayList;
import java.util.List;

public class BookList {

	private ArrayList<Book> Book = new ArrayList<>();
	private int capacity;
	
	public BookList() {
		this.capacity = 25;
	}
	
	public List<Book> getBooks() {
		return Book;
	}
	
	public void addBook(Book Books) {
		if(Book.size() != capacity) {
			Book.add(Books);
		} 
	}
	public void UpdateBook(int i, Book Books) {
		if(Book.size() != capacity) {
			Book.set(i, Books);
		} 
	}
	public void deleteBook(Book Books) {
		if(Book.size() != capacity) {
			Book.remove(Books);
		} 
	}
}