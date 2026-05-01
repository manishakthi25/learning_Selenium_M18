package webdriver_Methods;


import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Method {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		
		//Oepn the application
		driver.get("https://www.facebook.com");
		
	}

}
