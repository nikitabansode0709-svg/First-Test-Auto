package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_13B {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Frames.html#google_vignette");
        Thread.sleep(3000);


//-------------------single iframe
//        WebElement targetElement = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
//        driver.switchTo().frame(targetElement);
//        Thread.sleep(3000);
//
//        WebElement text = driver.findElement(By.cssSelector("input[type='text']"));
//        text.sendKeys("Hello...");
//
//        driver.switchTo().parentFrame();
//        Thread.sleep(3000);




//----------------------nested iframe
        WebElement nestedframe = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
        nestedframe.click();
        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",nestedframe);

        WebElement parantframe = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
        driver.switchTo().frame(parantframe);

        Thread.sleep(3000);
        WebElement childframe = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
        driver.switchTo().frame(childframe);

        Thread.sleep(3000);
        WebElement text = driver.findElement(By.xpath("//input[@type='text']"));
        text.sendKeys("Byy....");

        Thread.sleep(3000);
      //  driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();

        Thread.sleep(3000);
        WebElement singleframe = driver.findElement(By.xpath("//a[@href='#Single']"));
        singleframe.click();







    }
}
