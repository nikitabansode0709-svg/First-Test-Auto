package test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_3 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");
        Thread.sleep(5000);

        // get browser title
        String title = driver.getTitle();
        System.out.println(title);

        //current url
        String url = driver.getCurrentUrl();
        System.out.println(url);

     //   driver.manage().window().maximize();
        Thread.sleep(5000);


        Dimension d = new Dimension(300,500);
        driver.manage().window().setSize(d);

        Thread.sleep(5000);

        Point p = new Point(-1000,1000);
        driver.manage().window().setPosition(p);




    }
}
