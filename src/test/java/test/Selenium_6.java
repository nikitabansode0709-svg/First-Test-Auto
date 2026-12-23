package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_6 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.selenium.dev/");
        Thread.sleep(3000);

        //code 1
        String locator = "(//a[@class='nav-link'])[1]";    //address of WebElement on UI
        By by = By.xpath(locator);         //create the object of address
        WebElement ele_download_link = driver.findElement(by);   //locate and create the objectfor the secific Webelement
        ele_download_link.click();  //performing action on webelement



        //code 2
        By by_1 = By.xpath("(//a[@class='nav-link'])[1]");         //create the object of address
        WebElement ele_download_link_1 = driver.findElement(by_1);   //locate and create the objectfor the secific Webelement
        ele_download_link_1.click();  //performing action on webelement



        //code 3      -----------mostly used
        WebElement ele_download_link_2 = driver.findElement(By.xpath("(//a[@class='nav-link'])[1]"));
        ele_download_link_2.click();
        ele_download_link_2.getText();


        //code 4
        driver.findElement(By.xpath("(//a[@class='nav-link'])[1]")).click();


    }
}
