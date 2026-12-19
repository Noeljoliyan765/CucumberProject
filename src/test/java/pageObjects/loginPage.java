package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {

	WebDriver driver;
	
	public loginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//input[@id='user-name']")
	WebElement user;
	@FindBy(xpath = "//input[@id='password']")
	WebElement passwor;
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement submit;
	@FindBy(xpath = "//div[@class='app_logo']")
	WebElement logo;

	public void enterUsername(String username) {

		user.sendKeys(username);
	}
	public void enterPassword(String password) {

		passwor.sendKeys(password);
	}
	public void clickbtn() {

		submit.click();
	}
	public void logo() {

		logo.isDisplayed();
	}
	
	

}
