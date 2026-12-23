package test;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Selenium_16A {

    public static void main(String[] args) throws IOException {

        String path = "D:/Nikita Bansode/Sheets/Excel_DataFetch.xlsx";
        FileInputStream file = new FileInputStream(path);
        Workbook book = WorkbookFactory.create(file);
        Sheet sheet = book.getSheet("Sheet1");


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/html/html_tables.asp");

        //task 2 --------------------------------------------------------
        // Get data from HTML table as same

        WebElement cell = driver.findElement(By.xpath("//table[@id='customers']//tr[2]/td[1]"));
        String actual = cell.getText();

// Get data from Excel sheet
        String expected = sheet.getRow(1).getCell(0).getStringCellValue();

// Validate actual and expected data
        if (actual.equals(expected)) {
            System.out.println("Test Pass for Cell 1");
        } else {
            System.out.println("Test Fail for Cell 1");
        }

    }
}
