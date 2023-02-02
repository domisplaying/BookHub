import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookTest {

	private books b;
	private Book b1;
	private Book b2;
	private Book b3;
	private Book b4;
	private Book b5;
	private Book b6;
	private final int BOOK_SIZE = 6;

	
	@BeforeEach
	void setUp() throws Exception {
		b = new Book();
		b1 = new Book("Life of Dominic", "This is Dominic", 24, 10, "Anand", "Comedy");
		b2 = new Book("Life of Aiman", "This is Aiman", 2, 2, "Morokami", "Action");
		b3 = new Book("Life of Daniel", "This is Daniel", 10, 15, "Dan-yell", "Action");
		b4 = new Book("Life of Abdillah", "This is Abdil", 1, 5, "Lil Dil", "Supernatural");
		b5 = new Book("Life of Izac", "This is Izak", 6, 17, "Haha", "Action");
		b5 = new Book("Life of Darrren", "This is darren", 6, 17, "Under the sea", "Adventure");
		b.addBook(b1);
		b.addBook(b2);
		b.addBook(b3);
		b.addBook(b4);
		b.addBook(b5);
		b.addBook(b6);
	}
	
	@Test
	void testAddBook() {
		List<Book> testB = b.getBooks();
		assertEquals(testB.size(), BOOK_SIZE);
		//b.addBook(b1);
		//assertEquals(testB.size(), BOOK_SIZE + 1);
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testGetBookName() {
		fail("Not yet implemented");
	}

	@Test
	void testGetDescription() {
		fail("Not yet implemented");
	}

	@Test
	void testGetQuantity() {
		fail("Not yet implemented");
	}

	@Test
	void testGetPrice() {
		fail("Not yet implemented");
	}

	@Test
	void testGetAuthor() {
		fail("Not yet implemented");
	}

	@Test
	void testGetCategory() {
		fail("Not yet implemented");
	}

}
