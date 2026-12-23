package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Selenium_13_iframe {
    public static void main(String[] args) throws InterruptedException {

        //iframe

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");
        Thread.sleep(5000);

        WebElement confirm = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[2]"));
        confirm.click();

        ArrayList<String> address = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(address.get(1));

        Thread.sleep(3000);

        // enter in iframe
        WebElement tagretFrame = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
        driver.switchTo().frame(tagretFrame);

        WebElement tryit = driver.findElement(By.xpath("//button[text()='Try it']"));
        tryit.click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept();

        driver.switchTo().parentFrame();
        WebElement getyourwebsite = driver.findElement(By.xpath("//a[@id='getwebsitebtn']"));
        getyourwebsite.click();






    }
}
