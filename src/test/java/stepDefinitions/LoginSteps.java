package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
	
	WebDriver driver;
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = DriverFactory.initDriver();
        loginPage = new LoginPage(driver);
        loginPage.openUrl();
    }

    @When("user enters username and password")
    public void user_enters_credentials() {
        loginPage.login("tomsmith", "SuperSecretPassword!");
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in() {
        Assert.assertTrue(driver.getPageSource().contains("Secure Area"));
        driver.quit();
    }

}
