package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//input[@id='email']")WebElement emailid;
	@FindBy(xpath = "//input[@id='password']")WebElement password;
	@FindBy(xpath = "//input[@type='submit']")WebElement login;
	
	public Login(WebDriver driver) {		//constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enter_email(String email) {
		emailid.sendKeys(email);

	}
	
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	
	public void login_click() {
		login.click();
	}

}
