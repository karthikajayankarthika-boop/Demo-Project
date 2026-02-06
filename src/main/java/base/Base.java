package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Base {
	
	public WebDriver driver;
	
	String url="https://www.tutorialspoint.com/selenium/practice/register.php";
	
	@BeforeTest
	public void start() {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	//@BeforeMethod
	//public void url() {

	//}
	


}
