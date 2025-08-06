package Testcases;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Common.BrowserFactory;
import Elements.LoginElement;

public class Excelcheckout {
	WebDriver driver;
    LoginElement loginPage;
    String url;
 
    @BeforeClass
    public void init() {
        BrowserFactory browserFactory = new BrowserFactory();
        
        browserFactory.setup();
        driver = browserFactory.driver;
 
        loginPage = PageFactory.initElements(driver, LoginElement.class);
        url = driver.getCurrentUrl();
    }
	
	 @Test
	    public void runLoginTestsFromExcel() throws IOException {
	        String excelFilePath = "C:\\Users\\harikrishnan.b\\eclipse-workspace\\JunitP\\ExcelFile\\login_test_data.xlsx";
	      
	        FileInputStream fis = new FileInputStream(excelFilePath);
	 
	        try (Workbook workbook = new XSSFWorkbook(fis)) {
	            Sheet sheet = workbook.getSheetAt(0);
	 
	            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
	                Row row = sheet.getRow(rowIndex);
	                if (row == null) continue;
	 
	                String username = row.getCell(0).toString();
	                String password = row.getCell(1).toString();
	               
	                loginPage.setUsername(username);
	    	        loginPage.setPassword(password);
	    	        loginPage.setLoginButton();
	    	        driver.navigate().to(url);
	            }
	        }
	    }

}
