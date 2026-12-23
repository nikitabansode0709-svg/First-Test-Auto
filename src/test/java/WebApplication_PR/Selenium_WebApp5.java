package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_WebApp5 {

    public static void main(String[] args) throws InterruptedException {

        // Pintrest website

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://in.pinterest.com/");

        Thread.sleep(5000);

        //----------Login - Part 1
        WebElement LoginClick = driver.findElement(By.xpath("//div[@data-test-id='simple-login-button']"));
        LoginClick.click();

        Thread.sleep(2000);

        WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
        email.sendKeys("nikita.bansode0709@gmail.com");

        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        password.sendKeys("Nikita@123#");

        Thread.sleep(3000);

        WebElement Login = driver.findElement(By.xpath("//button[@type='submit']"));
        if(Login.isEnabled()){
            Login.click();
            System.out.println("Its Enable");
        }
        Thread.sleep(2000);

        //---------- Search Part 2

//        WebElement SearchBox = driver.findElement(By.xpath("//div[@class='box_k flexGrow_K']//input"));           //input[@data-test-id='search-box-input']            //input[@name='searchBoxInput']
//        SearchBox.sendKeys("Home decor ideas");
//        SearchBox.sendKeys(Keys.ENTER);



        //----------Exlpore part 3

        WebElement explore = driver.findElement(By.xpath("(//div[contains(@class,'pog_U iconButtonTransparentDarkGrayIcon_U')])[5]"));
        explore.click();

        Thread.sleep(2000);

        WebElement W_fashon = driver.findElement(By.xpath("//div[text()='Womens Fashion']"));
        W_fashon.click();




















    }
}
