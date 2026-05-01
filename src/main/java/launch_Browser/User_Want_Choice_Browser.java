package launch_Browser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.util.Scanner;

public class User_Want_Choice_Browser {
	static Scanner sc = new Scanner(System.in);
	public static void main(String []args) {
		
		System.out.println("Enter Browser: chrome / firefox / edge");
		String browser = sc.next().toLowerCase();

		System.out.println("Enter Application name (amazon, facebook, flipkart, Meesho, instagram):");
		String app = sc.next().toLowerCase();

		switch (browser)
		{
		case "chrome":
		    System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		    WebDriver driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.get("https://" + app + ".com");
		    break;

		case "firefox":
		    System.setProperty("webdriver.gecko.driver", "./driver/geckodriver.exe");
		    WebDriver driver2 = new FirefoxDriver();
		    driver2.manage().window().maximize();
		    driver2.get("https://" + app + ".com");
		    break;
		    
		case "edge":
			System.setProperty("webdriver.msedge.driver","./driver/msedgedriver.exe");
			WebDriver driver3 = new EdgeDriver();
			driver3.manage().window().maximize();
			driver3.get("https://" + app+ ".com");

		default:
		    System.out.println("Enter a valid Browser......");
		    break;
		}
	}
}

