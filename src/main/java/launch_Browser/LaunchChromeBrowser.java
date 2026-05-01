package launch_Browser;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChromeBrowser {

	public static void main(String [] args) {
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		new ChromeDriver();
	}
}
