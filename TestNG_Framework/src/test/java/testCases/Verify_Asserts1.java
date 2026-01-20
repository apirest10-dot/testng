package testCases;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
public class Verify_Asserts1 {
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
	try {
		Assert.assertEquals(Actual, Expected,"Title is Not Matching");
	} catch (AssertionError e) {
		System.out.println(e.getMessage());
	}
	
	driver.quit();
}
}
