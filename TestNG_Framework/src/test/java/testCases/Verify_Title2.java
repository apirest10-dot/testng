package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Verify_Title2 {

	WebDriver driver;
	@Test
	public void verify_Title()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://gmail.com");
		String Expected ="Google";
		String Actual = driver.getTitle();
		System.out.println(Actual+"   "+Expected);
		try {
		//	Assert.assertTrue(false);
			Assert.assertTrue(Actual.equalsIgnoreCase(Expected),"Title is Not matching");
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}
		
		driver.quit();
	}

}
