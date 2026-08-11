package MyTestCases;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyData {

	WebDriver driver = new ChromeDriver();

	String mywebsite = "https://smartbuy-me.com/smartbuystore/en/";

	
	Random rand = new Random();

	int[] prices = {1000,1400,1300};
	
	int randp =rand.nextInt(prices.length);
	String randprice = String.valueOf(prices[randp]) ;

		public void beforeTestSetup() {

		driver.get(mywebsite);
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
	
	
}
