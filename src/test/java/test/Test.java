package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;

import Pages.Login;
import Pages.Registration;
import base.Base;

public class Test extends Base {
	
	@org.testng.annotations.Test(priority = 0)
	public void test() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Registration r=new Registration(driver);
		
		r.first_name("Karthika");
		r.last_name("Jayan");
		r.user_name("Kath");
		r.enter_password("123456");
		r.click();
		r.click1();
	}
	
	@org.testng.annotations.Test(priority = 1)
	public void test1() {
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Login l=new Login(driver);
		l.enter_email("Karthika@gmail.com");
		l.enter_password("123456");
		l.login_click();
	}
}
