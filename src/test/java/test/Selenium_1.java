package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_1 {

    public static void main(String[] args) {

        System.out.println("Test");


        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");


    }
}
