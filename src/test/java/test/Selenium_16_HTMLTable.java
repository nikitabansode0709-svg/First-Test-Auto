package test;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Selenium_16_HTMLTable{

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/html/html_tables.asp");

//        List<WebElement> cell = driver.findElements(By.xpath("//table[@id='customers']//td"));
//        for(int i = 0; i<cell.size(); i++){
//            for(int j = 0;j<3;j++){
//
//            System.out.print(cell.get(j).getText()+",");
//        }
//            System.out.println( );
//        }




       // Task 1 --- print as like table format data
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='customers']//tr"));
        for (int i = 1; i < rows.size(); i++) {
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            for (WebElement cell : cells) {
                System.out.print(cell.getText() + ", ");
            }
            System.out.println();
        }
        driver.quit();


    }
}
