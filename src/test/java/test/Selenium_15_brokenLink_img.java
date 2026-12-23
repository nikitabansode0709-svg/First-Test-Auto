package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

public class Selenium_15_brokenLink_img {

    public static void main(String[] args) throws InterruptedException, IOException {

        // broken image and link
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.Amazon.com");
        Thread.sleep(5000);


        //How to validate broken Links
        System.out.println("Test");
        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println(links.size());
        for(WebElement link : links){

            String hrefvalue = link.getAttribute("href");
            if(hrefvalue != null && !hrefvalue.isBlank() && !hrefvalue.isEmpty()){

                //url validate
                //Url url = new(hrefValue);  //Constructor Deprecated so used below code
                URL url = URI.create(hrefvalue).toURL();
                HttpURLConnection connection = (HttpURLConnection)url.openConnection();
                connection.setRequestMethod("HEAD");
                connection.setConnectTimeout(5000);
                connection.connect();







            }
        }



    }
}
