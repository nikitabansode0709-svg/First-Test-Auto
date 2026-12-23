package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Selenium_WebApp8 {

    public static void main(String[] args) {

        // Good readers

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.goodreads.com/");


        //------------------------Login the application part 1------------------------------
        WebElement alredyAccount = driver.findElement(By.xpath("//a[text()='Sign In']"));
        alredyAccount.click();

        WebElement SignInEmail = driver.findElement(By.xpath("//button[@class='gr-button gr-button--dark gr-button--auth authPortalConnectButton authPortalSignInButton']"));
        SignInEmail.click();

        WebElement Email = driver.findElement(By.xpath("//input[@type='email']"));
        Email.sendKeys("nikita.bansode0709@gmail.com");

        WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
        password.sendKeys("Nikita@123#");

        WebElement SignInbutton = driver.findElement(By.xpath("//input[@id='signInSubmit']"));
        SignInbutton.click();

        //-----------------------SearchBar Part 2--------------------------------------------
        WebElement Searchbar = driver.findElement(By.xpath("(//input[@aria-controls='searchResults'])[1]"));
        Searchbar.sendKeys("Atomic Habits");

        WebElement submitbtn = driver.findElement(By.xpath("//button[@class='searchBox__icon--magnifyingGlass gr-iconButton searchBox__icon searchBox__icon--navbar']"));
        submitbtn.click();


        //-------------------Book details page display part 3 -----------------------------------------
      //  WebElement bookImg = driver.findElement(By.xpath("(//div[@class='Book'])[1]"));
        WebElement bookTitle = driver.findElement(By.xpath("(//span[@data-testid='book-item-title'])[1]"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", bookTitle);

       //  Actions act = new Actions(driver);
        // act.click(bookTitle).perform();
         bookTitle.click();

        //----------------------Add book to want to read part 4 ------------------------------------------------

        WebElement wanttoreadbtn = driver.findElement(By.xpath("(//button[@aria-label='Tap to shelve book as want to read'])[1]"));
        js.executeScript("arguments[0].scrollIntoView(true);", wanttoreadbtn);
        wanttoreadbtn.click();

        if(wanttoreadbtn.isDisplayed()){
            wanttoreadbtn.click();
            System.out.println("Selected button");
        }
        else{
//            wanttoreadbtn.click();
//            WebElement wanttoreadSecbtn = driver.findElement(By.xpath("//button[@class='Button Button--secondary Button--medium Button--block Button--active']"));
//            wanttoreadSecbtn.click();
//            WebElement closebtn = driver.findElement(By.xpath("//button[@aria-label='Close']"));
//            closebtn.click();
            System.out.println("Button is already selected");
        }

        //-----------------------------Change state to current reading part 5 --------------------------------------

        WebElement Want_toReadSelectd = driver.findElement(By.xpath("(//div[@class='Button__container Button__container--block'])[1]"));
        Want_toReadSelectd.click();

        WebElement current_reading = driver.findElement(By.xpath("//button[@aria-label='Currently Reading']"));
        current_reading.click();

        WebElement closebtn = driver.findElement(By.xpath("//button[@aria-label='Close']"));
        closebtn.click();


    }
}
