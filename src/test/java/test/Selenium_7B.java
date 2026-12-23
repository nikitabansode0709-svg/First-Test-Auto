package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selenium_7B {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/dropdown");

        Thread.sleep(3000);
        WebElement element = driver.findElement(By.xpath("//select[@id='dropdown']"));
        Select s = new Select(element);

       // s.selectByVisibleText("Option 1");
       // s.selectByValue(1);
        s.selectByIndex(2);

        WebElement element1 = driver.findElement(By.xpath("//select[@id='elementsPerPageSelect']"));
        s=new Select(element1);

        s.selectByValue("50");
      //  s.selectByIndex(2);


    }
}
