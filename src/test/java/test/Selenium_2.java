package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");
        Thread.sleep(300);

        driver.navigate().back();
        Thread.sleep(300);

        driver.navigate().forward();
        Thread.sleep(300);

        driver.navigate().refresh();


    }
}
