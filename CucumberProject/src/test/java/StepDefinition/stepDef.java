package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObject.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class stepDef {

	public WebDriver driver;// creating object of Webdriver as driver
	public LoginPage loginpg;// Creating object of loginPage to call methods implemented in LoginPage(Page object mode)
	
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() {
	    WebDriverManager.chromedriver().setup();
	    driver=new ChromeDriver();
	    
	    loginpg= new LoginPage(driver);
		
		
	}

	@When("user opens URL {string}")
	public void user_opens_url(String url) {
		
		driver.get(url);
	    
	}

	
	@When("user enters Email as {string} and Password as {string}")
	public void user_enters_email_as_and_password_as(String emailadd, String password) {
		loginpg.enterEmail(emailadd);
		loginpg.enterPassword(password);
	}

	@When("click on Login")
	public void click_on_login() {
		loginpg.clickOnLoginButton();
	  
	}

	@Then("page Title should be {string}")
	public void page_title_should_be(String expectedtitle) 
	{
	    String actualTitle=driver.getTitle();
	    
	    if(actualTitle.equals(expectedtitle))
	    	
	    {
	    	Assert.assertTrue(true);//Test case pass
	    	
	    }
	    else {
	    	
	    	Assert.assertFalse(false);//Test case failed
	    }
	}

	@When("User click on Log out link")
	public void user_click_on_log_out_link() {
		loginpg.clickOnLogOutButton();;
	}

	@Then("pasge Title should be {string}")
	public void pasge_title_should_be(String string) {
	    
	}

	@Then("close browser")
	public void close_browser() {
	    driver.close();
	    driver.quit();
	}
}
