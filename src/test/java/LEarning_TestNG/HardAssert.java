package LEarning_TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	
	@Test
	
	public void loginDWS() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		Assert.assertEquals(driver.getTitle(),"Facebook", "Validating Welcome Page");
		driver.findElement(By.linkText("Log in")).click();
		Assert.assertEquals(driver.getCurrentUrl().contains("login"), true);
		driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
		driver.findElement(By.id("Pasword")).sendKeys("Mani@123");
		driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
		WebElement logout = driver.findElement(By.linkText("Log out"));
		
		Assert.assertEquals(logout.isDisplayed(), true);
		logout.click();
		driver.quit();
		
	
	}
}