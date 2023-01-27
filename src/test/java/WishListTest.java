import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

class WishListTest {
	
	private WishList wl;
	private Book b1;
	private Book b2;
	private Book b3;
	private Book b4;
	private Book b5;
	private final int WISHLIST_SIZE = 5;
	

	@BeforeEach
	void setUp() throws Exception {
		wl = new WishList();
		b1 = new Book("Book1", "I am a book", 24, 10, "Booker", "Comedy");
		b2 = new Book("Book2", "I am a book", 2, 2, "Booker", "Thriller");
		b3 = new Book("Book3", "I am a book", 10, 15, "Booker", "Action");
		b4 = new Book("Book4", "I am a book", 1, 5, "Booker", "Romance");
		b5 = new Book("Book5", "I am a book", 6, 17, "Booker", "Supernatural");
		wl.addBook(b1);
		wl.addBook(b2);
		wl.addBook(b3);
		wl.addBook(b4);
		wl.addBook(b5);
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testWishlist() {
		fail("Not yet implemented");
	}

	@Test
	void testWishlistInt() {
		fail("Not yet implemented");
	}

	@Test
	void testGetBooks() {
		fail("Not yet implemented");
	}
	
	@Test
	void testAddBook() {
		List<Book> testWl = wl.getBooks();
		assertEquals(testWl.size(), WISHLIST_SIZE);
		wl.addBook(b1);
		assertEquals(testWl.size(), WISHLIST_SIZE + 1);
	}

	@Test
	void testFindBookByName() {
		fail("Not yet implemented");
	}

	@Test
	void testFindBooksByAuthor() {
		fail("Not yet implemented");
	}

}
