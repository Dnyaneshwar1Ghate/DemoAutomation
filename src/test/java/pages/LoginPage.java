package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	private By signupButton=By.xpath("(//ul[@class='nav navbar-nav']/li)[4]");
	
	private By email=By.xpath("//input[@data-qa='login-email']");
	private By pass=By.xpath("//input[@data-qa='login-password']");
	private By click=By.xpath("//button[@data-qa='login-button']");
	
	//constructor
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//action method
	public void clickOnSignupButton()
	{
		driver.findElement(signupButton).click();
	}
	public void enterPass(String passWord)
	{
		driver.findElement(pass).sendKeys(passWord);
	}
	public void enterEmail(String Email)
	{
		driver.findElement(email).sendKeys(Email);
	}
	public void clickOnSignUp()
	{
		driver.findElement(click).click();	
	}
		
	//business logic
	public void login(String pass , String email)
	{
		clickOnSignupButton();
	
		enterEmail(email);	
		enterPass(pass);
		clickOnSignUp();
	}
	

}
