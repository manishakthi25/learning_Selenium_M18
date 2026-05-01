package webdriver_Methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl_Method {
	public static void main (String [] args) {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		//Fetch the url of Current web page
		System.out.println(driver.getCurrentUrl());
	}

}
