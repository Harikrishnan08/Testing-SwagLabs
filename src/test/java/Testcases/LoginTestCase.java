package Testcases;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.PageFactory;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

import Common.BrowserFactory;
import Elements.LoginElement;
	 

public class LoginTestCase {
	 
		WebDriver driver;
	    LoginElement loginPage;
	 
	    @BeforeClass
	    public void init() {
	        BrowserFactory browserFactory = new BrowserFactory();
	        
	        browserFactory.setup();
	        driver = browserFactory.driver;
	 
	        loginPage = PageFactory.initElements(driver, LoginElement.class);
	    }
	 
	    @Test
	    public void testLogin() throws InterruptedException {
	        driver.get("https://www.saucedemo.com/");
	        driver.manage().window().maximize();
	 
	        loginPage.setUsername("standard_user");
	        loginPage.setPassword("secret_sauce");
	        loginPage.setLoginButton();
	 
	        Thread.sleep(3000);
	 
	        System.out.println("Login Test Completed");
	        driver.close();
	    }

}
