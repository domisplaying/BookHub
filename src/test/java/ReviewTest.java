import org.testng.annotations.Test;

import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;


import java.util.*;

class ReviewTest {
	
	private ReviewList rw;
	private Reviews r1;
	private Reviews r2;
	private Reviews r3;
	private Reviews r4;
	private Reviews r5;
	private final int REVIEWS_SIZE = 5;

	@BeforeTest
	void setUp() throws Exception {
		rw = new ReviewList();
		r1 = new Reviews(3, "dom", "game of thrones", "good", 4,"2023-02-01");
		r2 = new Reviews( 4,"dan-yell", "diary of a wimpy kid", "not bad", 3, "2023-02-01");
		r3 = new Reviews(5 ,"i-man", "dees big nuts", "10/10", 5, "2023-02-01");
		r4 = new Reviews( 6,"haharith", "barneys adventure", "help me", 5, "2023-02-01");
		r5 = new Reviews( 7,"lil dil", "art of war", "too many words", 1, "2023-02-01");
		rw.addReviews(r1);
		rw.addReviews(r2);
		rw.addReviews(r3);
		rw.addReviews(r4);
		rw.addReviews(r5);
	}

	@AfterTest
	void tearDown() throws Exception {
	}
	
	@Test
	void testGetReviews() {
		List<Reviews> testWl = rw.getReviews();

		Assert.assertEquals(testWl.size(),REVIEWS_SIZE);

	}
	
	@Test
	void testAddReview() {
		List<Reviews> testWl = rw.getReviews();

		Assert.assertEquals(testWl.size(), REVIEWS_SIZE);

		rw.addReviews(r1);
		Assert.assertEquals(testWl.size(), REVIEWS_SIZE + 1);
	}
	@Test
	void testEditReview() {
		List<Reviews> testWl = rw.getReviews();

		Assert.assertEquals(testWl.size(), REVIEWS_SIZE);

		rw.UpdateReviews(1,r1);
	}
	@Test
	void testDeleteReview() {
		List<Reviews> testWl = rw.getReviews();

		Assert.assertEquals(testWl.size(), REVIEWS_SIZE + 1);
		rw.deleteReviews(r1);
		Assert.assertEquals(testWl.size(), REVIEWS_SIZE - 1 + 1);

	}

}
