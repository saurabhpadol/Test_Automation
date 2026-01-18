package com.crm.BaseClass;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

	public class Admin_OrangeHRM_Assignment {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			driver.findElement(By.xpath("//span[text()='Admin']")).click();
			driver.findElement(By.xpath("(//button[@type='button'])[6]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='oxd-select-text--after']")).click(); 
			
			Actions act = new Actions(driver);
			act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
			act.sendKeys(Keys.TAB).sendKeys("Rahul Das").perform();
			Thread.sleep(5000);
			act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
			
			act.sendKeys(Keys.TAB).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
			
			act.sendKeys(Keys.TAB).sendKeys("SaurabhP").perform();
			act.sendKeys(Keys.TAB).sendKeys("Saurabh@1011").perform();
			act.sendKeys(Keys.TAB).sendKeys("Saurabh@1011").perform();
			
			act.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).perform();
			
//			driver.close();
		}
	}		

			
//			driver.findElement(By.xpath("//button[@type='submit']")).click();
//			
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.elementToBeClickable(
//			By.xpath("//label[normalize-space()='User Role']/following::div[contains(@class,'oxd-select-text-input')][1]"))).click();
//			
//			Actions actions = new Actions(driver);
//			actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
//			
//			WebElement employeeName = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));employeeName.click();
//			employeeName.sendKeys("DannyBhai");


//			driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']")).get(1).sendKeys("saurabhP");
//			Thread.sleep(2000);
//			
//			driver.findElements(By.xpath("//div[@class='oxd-select-text-input']")).get(0).click();
//			driver.findElement(By.xpath("//span[text()='Admin']")).click();
//			Thread.sleep(2000);
//			
//			driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Danny");
//			Thread.sleep(2000);
			
//			driver.findElements(By.xpath("//div[@class='oxd-select-text-input']")).get(1).click();
//			driver.findElement(By.xpath("//span[text()='Enabled']")).click();
//			Thread.sleep(2000);
//			
//			driver.findElement(By.xpath("//button[@type='submit']")).click();
//			Thread.sleep(2000);
//			

