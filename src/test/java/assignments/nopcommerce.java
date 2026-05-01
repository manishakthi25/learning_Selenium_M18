package assignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class nopcommerce {
	public static void main (String [] args) {
		
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe"); 
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.nopcommerce.com/");
		
		String act_title = driver.getTitle();
		if (act_title.equals("Free and open-source eCommerce platform. ASP.NET Core based shopping cart. - nopCommerce"))
		{
			System.out.println("Test passed...");
		}
		else {
			System.out.println("Test failed...");
		}
		driver.close();
	}

}
