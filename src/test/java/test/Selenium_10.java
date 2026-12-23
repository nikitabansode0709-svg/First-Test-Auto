package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Selenium_10 {
    public static void main(String[] args) throws InterruptedException {

        //child window handle

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");

        Thread.sleep(5000);

        WebElement alert = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[1]"));
        WebElement confirm = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[2]"));
        WebElement prompt = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[3]"));
        WebElement link = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[4]"));


        //main browser             0       0
        alert.click();         //  4       2
        confirm.click();       //  3       1
        prompt.click();       //   1       4
        link.click();         //   2       3


        System.out.println("------main browser address------");
        System.out.println(driver.getWindowHandle());         // main page address

        System.out.println("------main browser and child browser address-------");
        ArrayList<String> address = new ArrayList<String>(driver.getWindowHandles());

        for(int i = 0; i<address.size();i++){
            System.out.println(address.get(i));
        }

        System.out.println("-----Url based index----");
        driver.switchTo().window(address.get(0));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);

        driver.switchTo().window(address.get(1));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);

        driver.switchTo().window(address.get(2));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);

        driver.switchTo().window(address.get(3));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);

        driver.switchTo().window(address.get(4));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);










    }
}
