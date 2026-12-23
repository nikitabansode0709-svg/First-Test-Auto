package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;


public class Selenium_WebApp3 {

    public static void main(String[] args) throws InterruptedException {

        //Febrento Website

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

        driver.navigate().back();


        // Display product via screen part 3-------------------------------------------------------------

        WebElement Major_select = driver.findElement(By.xpath("//a[text()='Bedroom']"));
       // Major_select.click();
        act.moveToElement(Major_select).perform();

        //Thread.sleep(2000);

        WebElement sub_select = driver.findElement(By.cssSelector("img[alt='Double Bed']"));
       // WebElement sub_select = driver.findElement(By.xpath("(//div[@class='relative aspect-square w-full overflow-hidden bg-sky-50']//img)[1]"));
        sub_select.click();

        //Thread.sleep(2000);

          WebElement product_select = driver.findElement(By.xpath("(//div[@class='absolute inset-0 z-[1] opacity-0 transition-opacity duration-300 group-hover/image:opacity-100'])[2]"));
        product_select.click();
        //Thread.sleep(2000);


        //Image next next part 4 ------------------------------------------------------------

       WebElement imgNext = driver.findElement(By.xpath("(//button[@type='button'])[11]"));
       act.click(imgNext);
        //Thread.sleep(2000);
        act.click(imgNext);
        //Thread.sleep(2000);
        act.click(imgNext);


        //Thread.sleep(1000);



     // select Tenure months  5--------------------------------------------------------
       // WebElement Tenure = driver.findElement(By.xpath("//div[@class='grid grid-cols-3 gap-x-2 gap-y-3.5 sm:flex sm:flex-wrap sm:items-center']//button[1]"));
     WebElement Tenure = driver.findElement(By.xpath("//div[@class='grid grid-cols-3 gap-x-2 gap-y-3.5 sm:flex sm:flex-wrap sm:items-center']//button[1]"));
     Tenure.click();

     //Thread.sleep(2000);

         WebElement addTocart = driver.findElement(By.xpath("(//button[text()='Add to Cart'])[1]"));
         addTocart.click();

        /* String buttenText = addTocart.getText();
         if(buttenText.equals(addTocart)){
             addTocart.click();
             System.out.println("Product is added in cart");
         }else {
             System.out.println("Product is already in cart");
         }
*/
        //Thread.sleep(2000);


        // update quantity 6 --------------------------------------------------------------
      try {
          WebElement quantity = driver.findElement(By.xpath("//button[@aria-label='Increase quantity']"));          //button[@aria-label='Increase quantity']    ---  path[d='M12 5v14']
          // quantity.click();
          act.click(quantity).perform();
      }
      catch (StaleElementReferenceException e){
          WebElement quantity = driver.findElement(By.xpath("//button[@aria-label='Increase quantity']"));
          act.click(quantity).perform();
      }


        //Thread.sleep(2000);

       // act.scrollByAmount(0,300);

       /* WebElement proceedTopay = driver.findElement(By.xpath("//div[@class='mx-auto flex max-w-lg items-center gap-3']//button"));
        act.click(proceedTopay).perform();*/

        //Thread.sleep(2000);


        //package product 7---------------------------------------------------------------

        WebElement packaged = driver.findElement(By.xpath("//a[@href='/bangalore/furniture-rental-packages']"));
        packaged.click();

        //Thread.sleep(2000);

        WebElement priceRange = driver.findElement(By.xpath("//button[text()='₹1,000 – ₹2,000/mo']"));
        priceRange.click();

        //Thread.sleep(1000);

        WebElement sortList = driver.findElement(By.xpath("//button[@aria-haspopup='listbox']"));
        sortList.click();

        //Thread.sleep(2000);

        WebElement listOption = driver.findElement(By.xpath("//ul[@role='listbox']//li[2]"));
        listOption.click();

        //Thread.sleep(1000);

        WebElement product_clcik = driver.findElement(By.xpath("//div[@class='grid grid-cols-2 gap-2 md:gap-3 sm:grid-cols-3 lg:grid-cols-4']//div[1]"));
        product_clcik.click();

        //Thread.sleep(1000);


        // tenure select part 8----------------------------------------------------------------

        WebElement Tenure_1 = driver.findElement(By.xpath("//div[@class='grid grid-cols-3 gap-x-2 gap-y-3.5 sm:flex sm:flex-wrap sm:items-center']//button[3]"));
        Tenure_1.click();

        //Thread.sleep(2000);

        addTocart = driver.findElement(By.xpath("(//button[text()='Add to Cart'])[1]"));
        addTocart.click();

        //Thread.sleep(2000);

        //Logout -------------------------------------------------------------------

        WebElement myaccount = driver.findElement(By.xpath("//div[@class='group relative']//button[@aria-haspopup='menu']"));
        myaccount.click();

        //Thread.sleep(2000);

        WebElement logout = driver.findElement(By.xpath("//div[@role='menu']//button[1]"));
        logout.click();

        //Thread.sleep(2000);

      //  driver.close();


    }
}
