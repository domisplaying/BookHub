import java.util.*;

public class ReviewList {
	
	private ArrayList<Reviews> Review = new ArrayList<>();
	private int capacity;
	
	public ReviewList() {
		this.capacity = 25;
	}
	
	public List<Reviews> getReviews() {
		return Review;
	}
	
	public void addReviews(Reviews Reviews) {
		if(Review.size() != capacity) {
			Review.add(Reviews);
		} 
	}
	public void UpdateReviews(int i, Reviews Reviews) {
		if(Review.size() != capacity) {
			Review.set(i, Reviews);
		} 
	}
	public void deleteReviews(Reviews Reviews) {
		if(Review.size() != capacity) {
			Review.remove(Reviews);
		} 
	}
}

