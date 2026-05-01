package LEarning_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority_Atrribute {
	
	@Test (priority = 0) //(priority = -67)
	public void loginTest() {
		
		Reporter.log("Executing Login Test Case", true);
		}
	
	@Test (priority = -1) //(priority = -68) 
	public void registerTest () {
		
		Reporter.log("Executing Register Test Case", true);
	}
	
	@Test (priority = 100) //(priority = -66) 
	public void purchaseTest() {
		
		Reporter.log("Executing Purchase Test case", true);
	}

}
