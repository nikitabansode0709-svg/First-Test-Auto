package test;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.List;

public class Selenium_15A {

        public static void main(String[] args) throws InterruptedException, IOException {
//broken image
            WebDriver driver = new ChromeDriver();
            driver.get("https://www.reddit.com/r/yuzu/comments/1acp2vd/tloz_breath_of_the_wild_no_image_error_on_weapon/");
            driver.manage().window().maximize();
            Thread.sleep(1000);

            List<WebElement> eles = driver.findElements(By.xpath("//div[@id='subgrid-container']//img"));
            for (int i = 0; i < eles.size(); i++) {
                String data = eles.get(i).getAttribute("src");
                System.out.println(data);
                System.out.println("--------------");
            }

            for (WebElement image : eles) {
                String srcvalue = image.getAttribute("src");
                if (srcvalue != null && !srcvalue.isEmpty() && !srcvalue.isBlank()) //null
                {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    boolean IsLoaded = (Boolean) js.executeScript("return arguments[0].complete && " + "arguments[0].naturalWidth>0 ;", image);
                    if (IsLoaded == true) {
                        System.out.println("valid img");
                    } else {
                        System.out.println("broken img");
                    }
                }
            }
        }
    }

