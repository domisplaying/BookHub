import java.util.*;

public class WishList {
	
	private ArrayList<Book> books = new ArrayList<>();
	private int capacity;
	
	public WishList() {
		this.capacity = 25;
	}
	
	public WishList(int capacity) {
		this.capacity = capacity;
	}
	
	public List<Book> getBooks() {
		return books;
	}
	
	public void addBook(Book book) {
		if(books.size() != capacity) {
			books.add(book);
		} 
	}
	
	public Book findBookByName(String bookName) {
		for (Book b : books) {
			if (b.getBookName().equals(bookName)) return b;
		}
		return null;
	}
	
	public List<Book> findBooksByAuthor(String author) {
		ArrayList<Book> authorBooks = new ArrayList<>();
		for (Book b : books) {
			if (b.getAuthor().equals(author)) {
				authorBooks.add(b);
			}
		}
		return authorBooks;
	}
}
