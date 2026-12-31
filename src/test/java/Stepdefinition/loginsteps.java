package Stepdefinition;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
public class loginsteps 
{
	WebDriver driver;
	@Given("User should navigate to the application")
	public void userShouldNavigateToTheApplication() 
	{
	    WebDriverManager.chromedriver().setup();
	    driver=new ChromeDriver();
	    driver.get("https://demowebshop.tricentis.com/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
	}
	@Given("User should login as {string} and {string}")
	public void userShouldLoginAsAnd(String email1, String code) 
	{
		driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
		WebElement email=driver.findElement(By.xpath("//input[@id='Email']"));
		email.sendKeys(email1);
		WebElement password=driver.findElement(By.xpath("//input[@id='Password']"));
		password.sendKeys(code);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();	    
	}
	@Given("User search a {string}")
	public void userSearchA(String product) 
	{
		WebElement search=driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		search.sendKeys(product);
		driver.findElement(By.xpath("//input[@value='Search']")).click();
	}
	@When("User add the product to the cart")
	public void userAddTheProductToTheCart()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement addtocart=driver.findElement(By.xpath("//input[@value='Add to cart']"));
		js.executeScript("arguments[0].click();", addtocart);
	}
	    
	@Then("The cart badge should be updated")
	public void theCartBadgeShouldBeUpdated() throws InterruptedException
	{
		WebElement cartupdate=driver.findElement(By.xpath("//span[normalize-space()='Shopping cart']"));
		cartupdate.click();
		Thread.sleep(2500);
		WebElement value=driver.findElement(By.xpath("//input[@name='itemquantity7371848']"));
		value.getText();
		driver.quit();
	}
}
