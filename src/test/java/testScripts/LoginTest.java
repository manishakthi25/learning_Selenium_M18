/*package testScripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import generic_Utilities.File_utility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class LoginTest {
	
	@Test 
	public void loginTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(File_utility.getPropertyData("url"));
		
		//WelcomePage wp = new WelcomePage(driver);
		//wp.getLoginLink().click();
		
	    String email = File_utility.getPropertyData("email");
	    
	    LoginPage lp = new LoginPage(driver);
	    lp.getEmailTF().sendKeys(email);
	    lp.getPasswordTF().sendKeys(File_utility.getPropertyData("password"));
	    lp.getLoginButton().click();
	    
	    HomePage hp = new HomePage(driver);
	    Assert.assertEquals(hp.getAccountLink().getText(), "abc", email + "Verification Failed");
	    driver.quit();
	}

}
*/