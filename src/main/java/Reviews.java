
public class Reviews {
	public Reviews(Integer review_id, String username, String bookName, String reviewTxt, Integer review_rating,String date_posted) {
		super();
		this.Review_id = review_id;
		this.Username = username;
		this.bookName = bookName;
		this.reviewTxt = reviewTxt;
		this.Review_rating = review_rating;
		this.Date_posted = date_posted;
	}
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getReviewTxt() {
		return reviewTxt;
	}
	public void setReviewTxt(String reviewTxt) {
		this.reviewTxt = reviewTxt;
	}
	public Integer getReview_id() {
		return Review_id;
	}
	public void setReview_id(Integer review_id) {
		Review_id = review_id;
	}
	public Integer getReview_rating() {
		return Review_rating;
	}
	public void setReview_rating(Integer review_rating) {
		Review_rating = review_rating;
	}
	public String getDate_posted() {
		return Date_posted;
	}
	public void setDate_posted(String date_posted) {
		Date_posted = date_posted;
	}
	protected String Username;
	protected String bookName;
	protected String reviewTxt;
	protected Integer Review_id;
	protected Integer Review_rating;
	protected String Date_posted;

}
