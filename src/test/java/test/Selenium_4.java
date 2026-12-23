package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Selenium_4 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.rentmacha.com/");

        driver.manage().window().maximize();
        Thread.sleep(5000);



        WebElement ele_download_link_2 = driver.findElement(By.className("https://www.rentmacha.com/my-account/"));
        ele_download_link_2.click();


        // to close the current browser tab open by selenium
        //driver.close();


        // to close the browser tab open by selenium
         driver.quit();


         // webElement methods
       /* driver.getPageSource();
        Thread.sleep(5000);
        driver.getWindowHandle();
        Thread.sleep(5000);
        driver.getWindowHandles();
        Thread.sleep(5000);
        driver.switchTo();*/


    }}