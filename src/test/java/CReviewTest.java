import org.openqa.selenium.By;

//import necessary Selenium WebDriver classes
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class CReviewTest {
	private WebDriver webDriver;
	
  @Test
  public void checkCreate() {
	  
	  // Go to BookHub link
	  webDriver.navigate().to("http://localhost:8090/BookHub/create_review.jsp");

	  WebElement userName = webDriver.findElement(By.id("userName"));
	  userName.sendKeys("game of thrones");
	  WebElement bookName = webDriver.findElement(By.id("bookName"));
	  bookName.sendKeys("game of thrones");
	  WebElement reviewTxt = webDriver.findElement(By.id("reviewTxt"));
	  reviewTxt.sendKeys("good");
	  int myInt = 5;
	  WebElement Rating = webDriver.findElement(By.id("reviewRating"));
	  Rating.sendKeys(String.valueOf(myInt));
	  webDriver.findElement(By.id("createReview")).click();
	  
	  String message = webDriver.findElement(By.tagName("h1")).getText();
	  System.out.println(message);
	  Assert.assertEquals(message, "You have successfully posted a review!");
  }
  @BeforeTest
  public void beforeTest() {
	  
	  String chromeDriverDir = "C:\\Program Files\\Google\\Chrome\\chromedriver.exe";

	  System.setProperty("webdriver.chrome.driver", chromeDriverDir);

	  webDriver = new ChromeDriver(); 
  }

  @AfterTest
  public void afterTest() {
	//webDriver.quit();	
  }

}
