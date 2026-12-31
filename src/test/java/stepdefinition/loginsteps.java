package stepdefinition;
import java.time.Duration;         //USING SAUCE-DEMO WEBSITE AND THE SCENERIO IS LAOGIN SUCCESS AND LOGIN FAILURE
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
public class loginsteps {
	WebDriver driver;
//SCENERIO 1 LOGIN SHOULD BE FAILURE
	@Given("user should navigate to the application login1")
	public void userShouldNavigateToTheApplicationLogin1() 
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://sauce-demo.myshopify.com/account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));  
	}
	@Given("User enter username1 as GGgreenwaynrjnmari1996@gmail.com")
	public void userEnterUsername1AsGGgreenwaynrjnmari1996GmailCom() 
	{
		WebElement username=driver.findElement(By.xpath("//input[@id='customer_email']"));
		username.sendKeys("GGgreenwaynrjnmari1996@gmail.com");     
	}
	@Given("User enter password1 as saucedemo")
	public void userEnterPassword1AsSaucedemo() 
	{
		WebElement password=driver.findElement(By.xpath("//input[@id='customer_password']"));
		password.sendKeys("saucedemo");
	}
	@When("User click the login button1 button")
	public void userClickTheLoginButton1Button() 
	{
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();  
	}
	@When("Login should be failure")
	public void loginShouldBeFailure() throws InterruptedException 
	{
	  String url=driver.getCurrentUrl();
	  Thread.sleep(2500);
	  System.out.println("Login Unscuccessfull: "+url); 
	  driver.quit();
	}
//SCENERIO 2 LOGIN SHOULD BE SUCCESS
	@Given("user should navigate to the application login2")
	public void userShouldNavigateToTheApplicationLogin2() 
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://sauce-demo.myshopify.com/account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));     
	}
	@Given("User enter username2 as sathya natraj")
	public void userEnterUsername2AsSathyaNatraj() 
	{
		WebElement username=driver.findElement(By.xpath("//input[@id='customer_email']"));
		username.sendKeys("greenwaynrjnmari1996@gmail.com");     
	}
	@Given("User enter password2 as saucedemo")
	public void userEnterPassword2AsSaucedemo() 
	{
		WebElement password=driver.findElement(By.xpath("//input[@id='customer_password']"));
		password.sendKeys("saucedemo");   
	}
	@When("User click the login button2 button")
	public void userClickTheLoginButton2Button() 
	{
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();	    
	}
	@Then("Login should be success")
	public void loginShouldBeSuccess() throws InterruptedException 
	{
		String url=driver.getCurrentUrl();
		Thread.sleep(2500);
		System.out.println("Login successfully: "+url);
		driver.quit();    
	}		
	}

	


