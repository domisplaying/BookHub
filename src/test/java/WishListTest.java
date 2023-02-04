
import org.testng.annotations.Test;

import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;



import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WishListTest {
	
	private WishList wl;
	private Book b1;
	private Book b2;
	private Book b3;
	private Book b4;
	private Book b5;
	private final int WISHLIST_SIZE = 5;
	
	@Test
	public void testGetBooks() {
		//note that the testAddBook ran first meaning there are 2 book1
		List<Book> testWl = wl.getBooks();
		assertEquals(testWl.size(), WISHLIST_SIZE + 1);
	}

	@Test
	public void testFindBookByName() {
		Book testWl = wl.findBookByName("Book1");
		assertEquals(testWl, b1);
		Book test2Wl = wl.findBookByName("Book6");
		assertEquals(test2Wl, null);
	}

	@Test
	public void testFindBooksByAuthor() {
		List<Book> testWl = wl.findBooksByAuthor("Booker");
		//note that the testAddBook ran first meaning there are 2 book1
		assertEquals(testWl.size(), 3);
		List<Book> test2Wl = wl.findBooksByAuthor("Dan-yell");
		assertEquals(test2Wl.size(), 1);
		List<Book> test3Wl = wl.findBooksByAuthor("Dominic");
		assertEquals(test3Wl.size(), 0);
	}
	
	@Test
	public void testFindBooksByCategory() {
		List<Book> testWl = wl.findBooksByCategory("Action");
		assertEquals(testWl.size(), 2);
		List<Book> test2Wl = wl.findBooksByCategory("Romance");
		assertEquals(test2Wl.size(), 1);
		List<Book> test3Wl = wl.findBooksByCategory("Thriller");
		assertEquals(test3Wl.size(), 0);
	}
	
	@Test
	public void testFindBooksByPrice() {
		//note that the testAddBook ran first meaning there are 2 book1
		List<Book> testWl = wl.booksByPrice(20);
		assertEquals(testWl.size(), 6);
		List<Book> test2Wl = wl.booksByPrice(10);
		assertEquals(test2Wl.size(), 4);
	}
	
	@Test
	public void testAddBook() {
		List<Book> testWl = wl.getBooks();
		assertEquals(testWl.size(), WISHLIST_SIZE);
		wl.addBook(b1);
		assertEquals(testWl.size(), WISHLIST_SIZE + 1);
	}
	
	@BeforeEach
	public void beforeTest() {
		wl = new WishList();
		b1 = new Book("Book1", "I am a book", 24, 10, "Booker", "Comedy");
		b2 = new Book("Book2", "I am a book", 2, 2, "Booker", "Action");
		b3 = new Book("Book3", "I am a book", 10, 15, "Dan-yell", "Action");
		b4 = new Book("Book4", "I am a book", 1, 5, "Lil Dil", "Romance");
		b5 = new Book("Book5", "I am a book", 6, 17, "Haha", "Supernatural");
		wl.addBook(b1);
		wl.addBook(b2);
		wl.addBook(b3);
		wl.addBook(b4);
		wl.addBook(b5);
	}

	@AfterEach
	public void afterTest() {
	}

}
