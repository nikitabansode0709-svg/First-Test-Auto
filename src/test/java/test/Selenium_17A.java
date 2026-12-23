package test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_17A {

    // Nested Shadow Root
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.thetestingacademy.com/playwright/widgets/shadow-dom");

        Thread.sleep(5000);


        // parent ShadowRoot
        WebElement ParentHost = driver.findElement(By.cssSelector("tta-nested[id='nested-1']"));
        SearchContext shadowRoot_1 = ParentHost.getShadowRoot();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",ParentHost);

        // child shadowRoot
        WebElement ChildHost = shadowRoot_1.findElement(By.cssSelector("tta-input-card[data-testid='card-inside']"));
        SearchContext shadowRoot_2 = ChildHost.getShadowRoot();


        WebElement Email = shadowRoot_2.findElement(By.cssSelector("input[data-testid='card-inside-email']"));
        Email.sendKeys("nikita@gmail.com");

        WebElement password = shadowRoot_2.findElement(By.cssSelector("input[data-testid='card-inside-password']"));
        password.sendKeys("12345");

        WebElement submit = shadowRoot_2.findElement(By.cssSelector("button[data-testid='card-inside-submit']"));
        submit.click();




    }
}
