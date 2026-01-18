package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.Listeners.Sample.class)   //sample.java

public class Methods {
	@Test (enabled = false)
	public void hardAssert()  {
		String expected_data="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String actual_data="https://opensource-demo.orangehrmlive.com/";
		
//		assertEquals(actual_data,expected_data);
//		System.out.println("both are equal");
		
//		assertNotEquals(actual_data,expected_data);
//		System.out.println("both are not equal");
		
//		int a=10,b=10;
		
//		assertTrue(a==b,"a and b is not same");
//		System.out.println("a and b is same");
		
//		assertFalse(a==b,"a and b is same");
//		System.out.println("a and b is not same");
		
		String str=null;
		assertNull(str,"str is not null");
		System.out.println("str is null");
		
//		assertNotNull(str,"str is null");
//		System.out.println("str is not snull");		
	}
	@Test
	public void practicalHardAssert() throws InterruptedException  {
		
		String expected_url="https://www.myntra.com/";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.myntra.com/");
		assertEquals(driver.getCurrentUrl(),expected_url,"I am not in my targated page");
		System.out.println("I am in my targated page");	
		
		Actions act=new Actions(driver);
		WebElement men=driver.findElement(By.xpath("//a[@data-group='men']"));
		act.moveToElement(men).perform();

	    Thread.sleep(3000);
	
	    WebElement jackets=driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
	    assertTrue(jackets.isDisplayed(),"Jacket is not visible");
	    System.out.println("Jacket is visible");
	    
	    Thread.sleep(3000);
	    driver.quit();
	}
}
