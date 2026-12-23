package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Selenium_11 {

    public static void main(String[] args) throws InterruptedException {

       // multiple child browsers


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");

        Thread.sleep(5000);

        WebElement alert = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[1]"));
        WebElement confirm = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[2]"));
        WebElement prompt = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[3]"));
        WebElement link = driver.findElement(By.xpath("(//a[@class='w3-btn w3-margin-bottom'])[4]"));


        //main browser             0       0
        alert.click();         //  4       2
        confirm.click();       //  3       1
        prompt.click();       //   1       4
        link.click();         //   2       3

        Set<String> address = driver.getWindowHandles();

        for(String add : address){
            System.out.println(add);
        }

        System.out.println("--------------------");
        for(String add : address){
            if(!(add.equals(driver.getWindowHandle())));
            driver.switchTo().window(add);

            String url = driver.getCurrentUrl();

            boolean r = url.equals("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
            if(r == true){
                break;
            }
        }





    }
}
