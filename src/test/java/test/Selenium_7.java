package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_7 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://testkru.com/");
        Thread.sleep(3000);

        Actions act = new Actions(driver);
        act.scrollByAmount(0,1000);

        WebElement interaciotn = driver.findElement(By.id("(//a[@class='dropdown-toggle'])[2]"));
        interaciotn.click();

        Thread.sleep(3000);

        WebElement drag = driver.findElement(By.xpath("//a[@id='sidebarDragDropMenu']"));
        drag.click();
        Thread.sleep(3000);



        Thread.sleep(3000);

        WebElement box1 = driver.findElement(By.id("//div[@id='box1']"));
        WebElement feild = driver.findElement(By.id("//div[@id='dropZone1']"));



         act.moveToElement(box1).clickAndHold().moveToElement(feild).release().build().perform();
       // act.doubleClick(box1).moveToElement(feild).release().build().perform();

        Thread.sleep(3000);

    }
}
