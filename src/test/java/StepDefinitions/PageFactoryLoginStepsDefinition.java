package StepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageFactory.homePageFactory;
import PageFactory.loginPageFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PageFactoryLoginStepsDefinition {

	static WebDriver driver;
	loginPageFactory lp;
	homePageFactory hp;

	@Given("User is on login page")
	public void user_is_on_login_page() {
		// Write code here that turns the phrase above into concrete actions
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.saucedemo.com/v1/");

	}

	@When("User enters valid {string} and {string}")
	public void user_enters_valid_and(String username, String password) throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions

		lp = new loginPageFactory(driver);
		lp.enterusername(username);
		lp.enterpsswd(password);

	}

	@And("Clicks the login button")
	public void clicks_the_login_button() {
		// Write code here that turns the phrase above into concrete actions

		lp.entersubmit();
	}

	@Then("User is navigated to Home page")
	public void user_is_navigated_to_home_page() {
		// Write code here that turns the phrase above into concrete actions
		hp = new homePageFactory(driver);
		hp.logo();
		// Assert.assertTrue(driver.findElement(By.xpath("//div[@class='app_logo']")).isDisplayed(),
		// "Success");
	}

	@And("Close the browser")
	public void close_the_browser() {
		// Write code here that turns the phrase above into concrete actions
		//driver.close();
		driver.quit();
	}

}
