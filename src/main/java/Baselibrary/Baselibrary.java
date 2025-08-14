package Baselibrary;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import ExcelUtility.ExcelUtility;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Baselibrary  implements ExcelUtility{
	
    public static WebDriver driver = null;
    
	public void launchUrl() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}

	@Override
	public String getreaddata(int sheetno, int row, int col) {
		String path ="C:\\Users\\HP\\eclipse-workspace\\Automation_Maven_project\\testdata\\Book1.xlsx";
	    String val = null;
		try {
			FileInputStream fis = new FileInputStream(path);
			XSSFWorkbook wb = new XSSFWorkbook(fis);
			XSSFSheet sheet = wb.getSheetAt(sheetno);
			val = sheet.getRow(row).getCell(col).getStringCellValue();
		}
		catch(Exception e) {
			System.out.println("this exception occuer"+ e);
		}
		
		return val;
	}
}    



