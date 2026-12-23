package test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_9_alertPopup {

    public static void main(String[] args) throws InterruptedException {

        //Alert popup appeared

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Alerts.html");

        Thread.sleep(5000);

        WebElement alertEx = driver.findElement(By.xpath("//a[text()='Alert with Textbox ']"));
        alertEx.click();

        Thread.sleep(3000);

        WebElement alerbutton = driver.findElement(By.xpath("//button[@class='btn btn-info']"));
        alerbutton.click();
        Thread.sleep(3000);

        WebElement textinterupt = driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']"));
        textinterupt.click();

        Alert alertpopup = driver.switchTo().alert();
        String text = alertpopup.getText();

        System.out.println(text);
        Thread.sleep(2000);

        alertpopup.sendKeys("velocity");
        Thread.sleep(5000);

        alertpopup.accept();


        //to handle child browser using set collection

       // approach 1
      /*  String mainPage = driver.getWindowHandle();
        Set<String> browerAdds = driver.getWindowHandles();

        for(String addr : browerAdds){
            if(!(addr.equals(driver.getWindowHandle()))){

                driver.switchTo().window(addr);
            }
        }*/





    }
}
