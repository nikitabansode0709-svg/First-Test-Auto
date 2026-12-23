package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;


public class Selenium_WebApp2__Nt {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();


        driver.get("https://www.fabrento.com/");

        // Login part 1---------------------------------------------------------------------
        WebElement selectCity = driver.findElement(By.xpath("//div[@class='flex flex-col gap-2.5']//button[2]"));
        selectCity.click();

        //Thread.sleep(2000);

        WebElement LoginOption = driver.findElement(By.xpath("//div[@class='ml-2 hidden items-center gap-2 md:flex']//button"));
        LoginOption.click();

        //Thread.sleep(2000);

        WebElement Signup = driver.findElement(By.xpath(" //button[@class='flex w-full items-center justify-center gap-2 py-1 text-sm font-medium text-primary transition-colors hover:text-primary/80']"));
        Signup.click();

        //Thread.sleep(2000);

        WebElement Username = driver.findElement(By.xpath("//input[@autocomplete='email']"));
        Username.sendKeys("nikita.bansode0709@gmail.com");
        //Thread.sleep(2000);

        WebElement Password = driver.findElement(By.xpath("//input[@autocomplete='current-password']"));
        Password.sendKeys("erz513");
        //Thread.sleep(2000);

        WebElement signin = driver.findElement(By.xpath("//button[@type='submit']"));
        signin.click();


        Actions act = new Actions(driver);

        Thread.sleep(2000);
        //Search Text part 2-------------------------------------------------------------------

        WebElement searchIcon = driver.findElement(By.xpath("//div[@class='ml-auto flex items-center gap-1']//div//button[1]"));
        act.click(searchIcon).perform();

        Thread.sleep(2000);

        WebElement textTosearch = driver.findElement(By.xpath("//input[@placeholder='Search furniture to rent…']"));
        textTosearch.sendKeys("3 seater sofa");


        //Thread.sleep(2000);
        WebElement procuct_click = driver.findElement(By.xpath("//a[@class='flex items-center gap-4 px-4 py-3 transition-colors hover:bg-muted/50 sm:px-5 sm:py-4']"));
        procuct_click.click();






    }
}
