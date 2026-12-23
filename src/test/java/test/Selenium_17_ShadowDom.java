package test;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_17_ShadowDom {

    // single shadow Dom
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tree.taiga.io/project/taiga/timeline");
        Thread.sleep(5000);

        //parent host
        WebElement shadowHost = driver.findElement(By.xpath("//div[@ng-if='vm.project']//tg-legacy-loader"));

        SearchContext shadowRoot = shadowHost.getShadowRoot();

        WebElement issulink = shadowRoot.findElement(By.cssSelector("a[title='Issues']"));

        String value = issulink.getAttribute("href");
        System.out.println(value);
        issulink.click();
    }
}
