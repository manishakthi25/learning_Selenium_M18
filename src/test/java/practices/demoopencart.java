package practices;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoopencart {
	
	public static void main(String [] args) {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		
		//1. Launch browser
		WebDriver driver = new ChromeDriver();
		
		//2.Open URL demoopencart
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//3.Validate your title 
		String act_title = driver.getTitle();
		if (act_title.equals("Demo Web Shop"))
		{
			System.out.println("Test Passed.....");
		}
		else 
		{
			System.out.println("Test failed.....");
		}
		//4. close the browser
		driver.close();
		
	}

}
