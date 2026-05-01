package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_Wait {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.titleContains("Register"));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
		driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Password")));
		driver.findElement(By.id("Password")).sendKeys("Mani@123");
		
		driver.findElement(By.id("RememberMe")).click();
		wait.until(ExpectedConditions.elementToBeSelected(By.id("RememberMe")));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Log in']")));
		
		wait.until(ExpectedConditions.textToBe(By.xpath("//div[@class = 'header-links']/descendant::a[@class='account']"), "mani250608@gmail.com"));
	    System.out.println("User Logged in Successfully");
	    
	    driver.findElement(By.linkText("Log out")).click();
	    driver.quit();
		
		
	}

}
