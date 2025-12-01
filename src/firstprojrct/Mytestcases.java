package firstprojrct;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mytestcases {
	
	String MyWebSite="https://www.saucedemo.com/";
	WebDriver driver=new EdgeDriver();
	String UserName="standard_user";
	String PassWord="secret_sauce";
	String firstname="AHMAD";
	String LASTNAME="EID";
	String CODE="458";


	@BeforeTest
	public void mysetup() {
		driver.get(MyWebSite);
		driver.manage().window().maximize();
	}
	
	@Test
	
	public void Login() {
		WebElement username=driver.findElement(By.id("user-name"));
		WebElement password=driver.findElement(By.id("password"));
		WebElement login=driver.findElement(By.id("login-button"));
		
		username.sendKeys(UserName);
		password.sendKeys(PassWord);
		login.click();
		WebElement element1=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		WebElement element2=driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
		WebElement element3=driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
		WebElement element4=driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
		WebElement element5=driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
		WebElement element6=driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));

		element1.click();
		element2.click();
		element3.click();
		element4.click();
		element5.click();
		element6.click();
		
		WebElement thecart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		thecart.click();
		WebElement checkout=driver.findElement(By.id("checkout"));
		checkout.click();
		
		WebElement thefirstname=driver.findElement(By.id("first-name"));
		WebElement thelastname=driver.findElement(By.id("last-name"));
		WebElement thecode=driver.findElement(By.id("postal-code"));
		
		thefirstname.sendKeys(firstname);
		thelastname.sendKeys(LASTNAME);
		thecode.sendKeys(CODE);
		
		WebElement continueclick=driver.findElement(By.id("continue"));
		continueclick.click();
		
		WebElement finishlick=driver.findElement(By.id("finish"));
		finishlick.click();
		
		
			
		
	}
	
	
	@AfterTest
	
	public void AfterMyTest() {
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
