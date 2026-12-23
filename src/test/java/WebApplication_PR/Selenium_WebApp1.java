package WebApplication_PR;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;


public class Selenium_WebApp1 {
    public static void main(String[] args) throws InterruptedException {

        // Alison Empowerment

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);

       // WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        driver.get("https://alison.com/");
       // Thread.sleep(3000);

        // ---------------------------------- Login Page part 1 ---------------------------------------------
        WebElement Logpage = driver.findElement(By.xpath("//a[@class='link login-button nav__button nav__button--login']"));
        Logpage.click();

        WebElement Email = driver.findElement(By.xpath("(//input[@class='form-control '])[1]"));
        Email.sendKeys("nikita.bansode0709@gmail.com");
     //   Email.sendKeys("nikita.bansode0709"); --------invalid email

        WebElement Password = driver.findElement(By.xpath("(//input[@placeholder='Password'])[1]"));
        Password.sendKeys("Nikita@123#");

        WebElement Login = driver.findElement(By.xpath("//button[text()='Log In']"));
        Login.click();


        //---------- Invalid login credentials Email  part 2-------------------------------
//        String actualMsg = driver.findElement(By.xpath("//div[@class='login__error']")).getText();
//        String expectedMsg = "Please include an '@' in the email address. 'nikita.bansode0709' is missing an '@'.";
//        if(actualMsg.matches(expectedMsg)){
//            System.out.println("Its Invalid Email id validation working ");
//        }
//        else {
//            System.out.println("Its Invalid Email validation not working");
//        }


        //--------------------Search box functionality part 3 ----------------------------------
        WebElement searchText = driver.findElement(By.xpath("//input[@class='autocomplete_field']"));
        searchText.sendKeys("Introduction to conversational English");


//        ////---------------------------------ads handle-- this also work-----------------------------
//        WebElement targetframe = driver.findElement(By.cssSelector("iframe[id='aswift_1']"));
//        driver.switchTo().frame(targetframe);
//
//        WebElement closebutton = driver.findElement(By.xpath("//div[@class='close-button']"));
//        closebutton.click();
//
//        Thread.sleep(2000);
//               driver.switchTo().parentFrame();
        //-------------------------------------------------------------------------------------------

        WebElement SearchIcon = driver.findElement(By.xpath("//button[@aria-label='Search']"));
        SearchIcon.click();

//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("window.scrollBy(0,1000)");

        Thread.sleep(5000);

        Actions actions = new Actions(driver);
        actions.scrollByAmount(0, 40000).perform();

        //----------------------Course display button part 4-----------------------------------------


//        WebElement More_info_btn = driver.findElement(By.xpath("(//a[@class='card__more card__more--mobile'])[1]"));
//        More_info_btn.click();

//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("document.querySelector('.popup-class').remove();");

        WebElement courseTextClick = driver.findElement(By.xpath("(//div[@class='card__info'])[1]"));
        courseTextClick.click();


        //-----------------------Save the course part 5--------------------------------------------

        WebElement SaveCourse = driver.findElement(By.xpath("(//div[@class='save-for-later'])[3]"));
        SaveCourse.click();

        WebElement SaveMsg = driver.findElement(By.xpath("//div[@class='success-toast']"));
        String actualMsg = SaveMsg.getText();
        System.out.println(actualMsg);


        //----------------------- Save the course msg validation part 6------------------------------
        String expectedMsg = "Saved For Later\n" +
                              "View Saved Courses";

        if(actualMsg.equals(expectedMsg)){
            System.out.println("---Course Saved---");
        }
        else {
            System.out.println("---Course Removed---");
        }

        //-------------------------- Start the course button part 7 ----------------------------------
        WebElement StartCourse = driver.findElement(By.xpath("//div[@class='intro__nav']//a[1]"));
        StartCourse.click();

        Thread.sleep(2000);
        driver.navigate().back();









    }
}
