import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookTest {

	private BookList bt;
	private Book b1;
	private Book b2;
	private Book b3;
	private Book b4;
	private Book b5;
	private final int BOOK_SIZE = 5;
	
	@BeforeEach
	void setUp() throws Exception {
		bt = new BookList();
		b1 = new Book("Life of Abdillah", "The life of Abdillah", 31, 16, "Lil-Dil", "Supernatural");
		b2 = new Book( "Life of Dominic", "The life of Dominic", 24, 10, "Domisplaying", "Comedy");
		b3 = new Book("Life of Daniel", "The life of Daniel", 22, 12, "Dani-yell", "Romance");
		b4 = new Book( "Life of Izac", "The life of Izac", 36, 13, "6Izac", "Action");
		b5 = new Book( "Life of Aiman", "The life of Aiman", 21, 11, "Anand", "Comedy");
		bt.addBook(b1);
		bt.addBook(b2);
		bt.addBook(b3);
		bt.addBook(b4);
		bt.addBook(b5);
	}
	


	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testGetBooks() {
		List<Book> testBt = bt.getBooks();
		assertEquals(testBt.size(),BOOK_SIZE);
	}
	
	@Test
	void testAddBook() {
		List<Book> testBt = bt.getBooks();
		assertEquals(testBt.size(), BOOK_SIZE);
		bt.addBook(b1);
		assertEquals(testBt.size(), BOOK_SIZE + 1);
	}

	@Test
	void testEditBook() {
		List<Book> testBt = bt.getBooks();
		assertEquals(testBt.size(), BOOK_SIZE);
		bt.UpdateBook(1,b1);
	}
	@Test
	void testDeleteBook() {
		List<Book> testBt = bt.getBooks();
		assertEquals(testBt.size(), BOOK_SIZE);
		bt.deleteBook(b1);
		assertEquals(testBt.size(), BOOK_SIZE - 1 );
	}


}
