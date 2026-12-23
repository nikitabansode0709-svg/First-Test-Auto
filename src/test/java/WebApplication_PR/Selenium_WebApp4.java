package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_WebApp4 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.Amazon.com");

//   //    driver.findElement(By.xpath("//button[@alt='Continue shopping']"));
//        if( WebElement contine_shop.isDisplayed();) {
//            driver.findElement(By.xpath("//button[@alt='Continue shopping']"));
//
//            contine_shop.click();
//
//        }
//        else{
//            System.out.println("not found");
//        }

//        WebElement dismis = driver.findElement(By.xpath("//input[@data-action-type='DISMISS']"));
//        dismis.click();
         Thread.sleep(2000);


        Actions act = new Actions(driver);

        WebElement Hello_sign = driver.findElement(By.xpath("//a[@data-nav-ref='nav_ya_signin']"));
        Hello_sign.click();

        String attribute_value = Hello_sign.getAttribute("href");
        System.out.println(attribute_value);

        //-----------
//        WebElement mobile = driver.findElement(By.xpath("//input[@id='ap_email_login']"));
//        mobile.sendKeys("8010967904");
//
//        WebElement button = driver.findElement(By.xpath("//input[@class='a-button-input']"));
//        button.sendKeys("");




    }
}
