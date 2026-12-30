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

public class loginsteps {
	WebDriver driver;
	
	@Given("user should navigate to the application login")
	public void userShouldNavigateToTheApplicationLogin() 
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
	    
	}
	@Given("User clicks on the login link")
	public void userClicksOnTheLoginLink() throws InterruptedException 
	{
		driver.findElement(By.xpath("//a[normalize-space()='Practice']")).click();
		WebElement one=driver.findElement(By.xpath("//a[normalize-space()='Test Login Page']"));
		one.click();
		Thread.sleep(2500);
	}
	@Given("User enter username as student")
	public void userEnterUsernameAsStudent()
	{
		
		WebElement two=driver.findElement(By.xpath("//input[@id='username']"));
		two.sendKeys("student");
		
	   
	}
	@Given("User enter password as Password123")
	public void userEnterPasswordAsPassword123()
	 {
	   WebElement three=driver.findElement(By.xpath("//input[@id='password']"));
	   three.sendKeys("Password123");
	}
	@When("User click the login button button")
	public void userClickTheLoginButtonButton() throws InterruptedException 
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement submit=driver.findElement(By.xpath("//button[@id='submit']"));
		js.executeScript("arguments[0].click();", submit);
		Thread.sleep(2500);
	   
	}
	@Then("Login should be success")
	public void loginShouldBeSuccess() 
	{
	   String successurl=driver.getCurrentUrl();
	   System.out.println(successurl);
	   driver.quit();
	}

}
