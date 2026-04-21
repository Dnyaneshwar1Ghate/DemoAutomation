package test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void textValidUserLogin()
	{
		LoginPage loginPage=new LoginPage(driver);
		loginPage.clickOnSignupButton();
		loginPage.enterEmail("dghate2013@gmail.com");
		loginPage.enterPass("Dghate@2004");
		loginPage.clickOnSignUp();	
		
		
		List<WebElement> names = driver.findElements(By.xpath("//div[@class='productinfo text-center']/p"));
		List<WebElement> buttons = driver.findElements(By.xpath("//a[contains(text(),'Add to cart')]"));

		for (int i = 0; i < names.size(); i++) {

		    String productName = names.get(i).getText();

		    if (productName.contains("Men Tshirt")) {
		        buttons.get(i).click(); // ✅ matching index
		        
		        System.out.println("Clicking product: " + productName);
		        
		        break;
		    }
		}
		
		/*List<WebElement>listOfProduct=driver.findElements(By.xpath("//div[@class='single-products']"));
			
			
		for(WebElement prod:listOfProduct)
		{
			String productName =prod.findElement(By.xpath("//div[@class='productinfo text-center']/p")).getText();
			System.out.println(productName);
		
			
			if(productName.contains("Stylish Dress"))
			{
				WebElement addtoCart=prod.findElement(By.xpath("//div[@class='single-products']/div/a"));
				addtoCart.click();
				System.out.println("product added successfully....than you");
				break;
			}
		}*/
		
		//signup details
		
	}
	
}
