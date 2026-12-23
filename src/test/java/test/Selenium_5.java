package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_5 {

    //pass the object in any browser
    void script(WebDriver driver) throws InterruptedException {
        driver.get("https://www.rentmacha.com/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    //cant not use same script with multiple browses
// code inside the method is duplicate
    void script_1(ChromeDriver driver) throws InterruptedException {
        driver.get("https://www.rentmacha.com/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }


    void script_2(EdgeDriver driver) throws InterruptedException {
        driver.get("https://www.rentmacha.com/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    void script_3(FirefoxDriver driver) throws InterruptedException {
        driver.get("https://www.rentmacha.com/");
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }





    public static void main(String[] args) throws InterruptedException {
        Selenium_5 x = new Selenium_5();

        //cross browser testing using up casting
        x.script(new ChromeDriver());
        Thread.sleep(5000);
        x.script(new FirefoxDriver());
        Thread.sleep(5000);
        x.script(new EdgeDriver());


        //we can declare this type also
        FirefoxDriver firefox = new FirefoxDriver();
        x.script(firefox);

        // cant use same script with multiple browser
        
        x.script_1(new ChromeDriver());
        Thread.sleep(5000);
        x.script_2(new EdgeDriver());
        Thread.sleep(5000);
        x.script_3(new FirefoxDriver());



    }
}
