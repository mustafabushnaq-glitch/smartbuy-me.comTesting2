package MyTestCases;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import javax.swing.border.TitledBorder;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
//
//https://smartbuy-me.com/smartbuystore/en/
//1- go to smartbuy website 
//2- create sing in and sign up 
//3- go to iphone section via the search in the home page 
//4- try to add the item to the cart with this amount (1000,1500,1700) randomly selected
//5- make assertion that the website will give an error msg that the quantity is not available 
public class MyTestCases extends MyData {

	WebDriverWait wait;
	JavascriptExecutor js;
	

	@BeforeTest

	public void mySetup() {

		beforeTestSetup();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;

	}

	@Test(priority = 1, enabled = true)
	public void Test1() throws InterruptedException {

		WebElement search = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Search...']")));
		search.sendKeys("iphone");
		search.sendKeys(Keys.chord(Keys.ARROW_DOWN, Keys.ENTER));

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-controls='filter-v-price']")))
				.click();
		
		Thread.sleep(1000);
         
		WebElement from = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='filter.v.price.gte']")));
		Thread.sleep(1000);
		from.click();
		from.clear();
		from.sendKeys(randprice);

		WebElement to = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='filter.v.price.lte']")));
		to.sendKeys(randprice);

		System.out.println(randprice);
		WebElement msg = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[@class='empty-state__description']")));
		Assert.assertTrue(msg.getText().contains("Your criteria did not match any products."));

		
		

	}

}
