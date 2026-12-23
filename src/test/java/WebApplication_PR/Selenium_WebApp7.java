package WebApplication_PR;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;


public class Selenium_WebApp7 {
    public static void main(String[] args) throws InterruptedException {

        //Ferant n petals -fnb website


        WebDriver driver = new ChromeDriver();
       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://www.fnp.com/");

        Thread.sleep(5000);

        // -------------------------------------------current url Part 1
        String url = driver.getCurrentUrl();
        driver.navigate().refresh();

        String ExpectedUrl = "https://www.fnp.com/";

        if(url.equals(ExpectedUrl)){
            System.out.println("Pass url");
        }
        System.out.println(url);

        Thread.sleep(2000);

        WebElement locator = driver.findElement(By.xpath("(//div[@class='flex items-center gap-2'])[2]"));
        locator.click();

        Thread.sleep(2000);

//        WebElement country = driver.findElement(By.xpath("//div[@class='ml-0']"));
//        Select dropdown = new Select(country);
//        dropdown.selectByVisibleText("India");

        Thread.sleep(2000);

        WebElement zipcode = driver.findElement(By.xpath("//input[@id='pincode-location-input']"));
        zipcode.sendKeys("401404");

        Thread.sleep(2000);

        WebElement confirm = driver.findElement(By.xpath("(//button[@aria-label='button'])[3]"));
        if(confirm.isEnabled()){
            confirm.click();
        }
        Thread.sleep(5000);

        //-------------------------------------------Search bar part 2

        WebElement search = driver.findElement(By.xpath("//input[@id='search_bar']"));
        search.sendKeys("Flowers",Keys.ENTER);

        Thread.sleep(5000);

        WebElement sort = driver.findElement(By.xpath("//div[@class='relative flex cursor-pointer justify-between rounded-xl border-1 px-12 py-10  ']"));
        sort.click();

        Thread.sleep(5000);

//        WebElement newOne = driver.findElement(By.xpath("//div[text()='Dried Sola Wood Rose Bouquet']"));
//        newOne.click();
//
//        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");

        Thread.sleep(5000);

        //-------------------------------------Category product display part 3

        WebElement Main_category = driver.findElement(By.xpath("//a[@aria-label='Hatke']"));
        Actions act = new Actions(driver);
        act.moveToElement(Main_category).perform();

        Thread.sleep(5000);

        WebElement sub_category = driver.findElement(By.xpath("//div[text()='All Gen Z Gifts']"));
      //  sub_category.click();
        act.click(sub_category).perform();

        Thread.sleep(2000);

        WebElement productF = driver.findElement(By.xpath("(//div[@class='pt-8 sm:p-12'])[1]"));
        productF.click();



        //---------------------------Category product add that add to cart part 4
//        //child page tab
        ArrayList<String> address = new ArrayList<String>(driver.getWindowHandles());
        for(int i = 0; i<address.size();i++){
            System.out.println(address.get(i));
        }

        driver.switchTo().window(address.get(1));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(25000);

        WebElement AddTocart = driver.findElement(By.xpath("(//div[@class='flex items-center justify-center gap-8'])[1]"));
        AddTocart.click();

         Thread.sleep(5000);

        driver.close();

        driver.switchTo().window(address.get(0));
        System.out.println(driver.getCurrentUrl());

        Thread.sleep(5000);

//        //--------------------------Product DIsplay in cart option part 5
//
        WebElement Cartbutton = driver.findElement(By.xpath("//button[@title='Cart']"));
        Cartbutton.click();

        Thread.sleep(5000);

//        //----------------------------Product Remove from cart option Part 6

        WebElement Removecart = driver.findElement(By.xpath("(//button[@type='button'])[3]"));
        Removecart.click();

        Thread.sleep(5000);

        WebElement removebutton = driver.findElement(By.xpath("//div[text()='Yes, Remove']"));
        removebutton.click();

        Thread.sleep(3000);

        driver.navigate().back();

        Thread.sleep(3000);

        //----------------------------Birthday occasion  Products part 7

        WebElement Birthday = driver.findElement(By.xpath("(//a[@class='flex items-center justify-center gap-4'])[1]"));
        act.moveToElement(Birthday).perform();

        Thread.sleep(2000);

        WebElement SelectSubCategory = driver.findElement(By.xpath("//div[text()='All Gifts']"));
        SelectSubCategory.click();

        Thread.sleep(2000);

        //----------------------------Filter apply part 8

        WebElement FilterPrice1 = driver.findElement(By.xpath("(//input[@data-testid='input_field'])[2]"));
        FilterPrice1.clear();
        String expectedvalue = "0";
        if(FilterPrice1.getText().equals(expectedvalue)) {
            FilterPrice1.sendKeys("500");
        }
        Thread.sleep(2000);

//        WebElement FilterPrice2 = driver.findElement(By.xpath("(//input[@data-testid='input_field'])[3]"));
//        FilterPrice2.clear();
//        Thread.sleep(1000);
//        FilterPrice2.sendKeys("2000",Keys.ENTER);

        Thread.sleep(3000);

        WebElement priceDropMenu = driver.findElement(By.xpath("(//button[@class='flex w-full items-center justify-between text-left focus:outline-none mb-20'])[1]"));
        priceDropMenu.click();

        Thread.sleep(2000);

        WebElement delivery = driver.findElement(By.xpath("//div[@class='w-full max-w-full overflow-hidden border-t border-gray-100 px-20 py-16'][2]"));
        delivery.click();

        Thread.sleep(2000);

        WebElement deliveryDropMenu = driver.findElement(By.xpath("(//div[@class='flex items-center py-10 text-14'])[1]"));
        deliveryDropMenu.click();

        Thread.sleep(2000);

        WebElement Gift = driver.findElement(By.xpath("(//div[@class='w-full max-w-full overflow-hidden border-t border-gray-100 px-20 py-16'])[3]"));
        Gift.click();

        Thread.sleep(2000);

        WebElement GiftDropMenu = driver.findElement(By.xpath("(//div[@class='flex items-center py-10 text-14'])[1]"));
        GiftDropMenu.click();

        Thread.sleep(2000);

        WebElement SortRecomm = driver.findElement(By.xpath("//button[@class='text-14']"));
        SortRecomm.click();

        Thread.sleep(2000);

        WebElement newitem = driver.findElement(By.xpath("//button[@id='createdTimestamp']"));
        newitem.click();

        Thread.sleep(2000);

      //  js.executeScript("window.scrollBy(0,2000)");
      //  WebElement scrollelement = driver.findElement(By.xpath("//div[text()='Divine Ganesha & Ferrero Delight Box']"));
      //  Thread.sleep(2000);

        //-----------------------------------Luxe category select part 9--------------------------------------------

        WebElement Luxecategory = driver.findElement(By.xpath("//span[text()='LUXE']"));
        Luxecategory.click();

        Thread.sleep(2000);

        WebElement hamper = driver.findElement(By.cssSelector("img[alt='Luxury Gift Boxes']"));
        hamper.click();

        Thread.sleep(2000);

//        WebElement select1Hamper = driver.findElement(By.xpath("//a[@class='flex h-full w-full']"));
//        select1Hamper.click();
//
//        driver.switchTo().window(address.get(3));
//        System.out.println(driver.getCurrentUrl());
//        Thread.sleep(18000);
//
//        WebElement availablegifts = driver.findElement(By.xpath("//div[@class='absolute inset-y-0 right-0 top-0 flex h-full items-center justify-center p-12']"));
//        availablegifts.click();
//
//        Thread.sleep(5000);
        driver.navigate().back();
//        Thread.sleep(5000);
//        driver.quit();
//
//        driver.switchTo().window(address.get(0));
//        System.out.println(driver.getCurrentUrl());

        Thread.sleep(2000);

        //---------------------------------unique Gits page and quite part 10-------------------------------

        WebElement Gifts = driver.findElement(By.xpath("//span[text()='Birthday']"));
      //  act.moveToElement(Gifts);
        Gifts.click();

       Thread.sleep(2000);

//        WebElement sGift = driver.findElement(By.xpath("(//div[text()='Spiritual Gifts'])[2]"));
//        sGift.click();

        Thread.sleep(2000);

        driver.quit();



















    }
}
