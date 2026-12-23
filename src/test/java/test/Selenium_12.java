package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class Selenium_12 {

    public static void main(String[] args) throws InterruptedException {

        // child of child borwser handler

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");

        Thread.sleep(5000);

        WebElement alert = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[1]"));
        alert.click();

//        // Apporach 1 switch to child bgowser popup using set collection
//        Set<String> address = driver.getWindowHandles();
//        System.out.println("--------------------");
//        for (String add : address) {
//            if (!(add.equals(driver.getWindowHandle()))) ;
//            driver.switchTo().window(add);
//
//        }

        // Approach 2 switch to child bgowser popup using List collection base on Index Logic
        ArrayList<String> address1 = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(address1.get(1));




        //child of child element
        WebElement GetourWebsite = driver.findElement(By.xpath("//a[@id='getwebsitebtn']"));
        GetourWebsite.click();

    }
}
