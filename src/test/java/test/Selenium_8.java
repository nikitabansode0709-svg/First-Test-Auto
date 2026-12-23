package test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Selenium_8 {
    public static void main(String[] args) throws IOException, InterruptedException {

        WebDriver driver =  new ChromeDriver();
        driver.get("https://www.fabrento.com/delhi-ncr");
        driver.manage().window().maximize();

        WebElement cupon = driver.findElement(By.xpath("//div[@class='rounded-2xl border border-primary/10 bg-primary/5 p-4 sm:p-5']"));

         // scroll down option
       /* JavascriptExecutor js = (JavascriptExecutor )driver;
        js.executeScript("arguments[0].scrollIntoView(true);",cupon);*/




        //take screenshoot

        //random number
     /*   Random random = new Random();
        int randomNumber = random.nextInt(10000);*/


        //time and date format
       // String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss"));

        TakesScreenshot t = (TakesScreenshot) driver;


        for(int i = 0; i<=5; i++) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss"));

            File source = t.getScreenshotAs(OutputType.FILE);
            //   File dest = new File("D:\\Nikita Bansode\\TestPhoto\\testcase01"+"_"+randomNumber+".png");

            File dest = new File("D:\\Nikita Bansode\\TestPhoto\\testcaseTimeDate" + "_" + timestamp + ".png");
            FileHandler.copy(source, dest);
            Thread.sleep(3000);
        }



    }
}
