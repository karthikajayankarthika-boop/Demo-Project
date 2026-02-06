package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//input[@id='firstname']")WebElement firstname;
	@FindBy(xpath = "//input[@id='lastname']")WebElement lastname;
	@FindBy(xpath = "//input[@id='username']")WebElement username;
	@FindBy(xpath = "//input[@id='password']")WebElement password;
	@FindBy(xpath = "//input[@value='Register']")WebElement register ;
	@FindBy(xpath = "//a[@type='submit']")WebElement backtoLog;
	
	public Registration(WebDriver driver) {		//constructor
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void first_name(String name) {
		firstname.sendKeys(name);
	}
	
	public void last_name(String last) {
		lastname.sendKeys(last);
	}
	
	public void user_name(String user) {
		username.sendKeys(user);
	}
	
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	
	public void click() {
		register.click();
	}
	
	public void click1() {
		backtoLog.click();
	}

}
