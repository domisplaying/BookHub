import org.openqa.selenium.By;


//import necessary Selenium WebDriver classes
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class LoginTest {
	private WebDriver webDriver;
	
  @Test
  public void checkLogin() {
	  
	  // Go to BookHub link
	  webDriver.navigate().to("http://localhost:8090/BookHub/login.jsp");
	  
	  WebElement username = webDriver.findElement(By.id("loginUsername"));
	  username.sendKeys("Sariya");
	  WebElement password = webDriver.findElement(By.id("loginPassword"));
	  password.sendKeys("we");
	  webDriver.findElement(By.id("loginButton")).click();
	  
	  String message = webDriver.findElement(By.tagName("h2")).getText();
	  
	  Assert.assertEquals(message, "Username: Sariya");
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
