package WebApplication_PR;
//package org.example.adidas;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
public class Selenium_WebApp9 {
        public static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            driver.get("https://jstestingacademy.co.in/qa-apps/?utm_source=chatgpt.com");
            //Thread.sleep(8000);

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,300)");
//js.executeScript(By.xpath(""))
//        js.executeScript(String.valueOf(By.xpath("//a[@href='travelgo/index.html']")));
//        WebElement travel_page = driver.findElement(By.xpath("a[href='travelgo/index.html']"));
//        travel_page.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement travel_page = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[@href='travelgo/index.html']")
                    )
            );

            travel_page.click();


            WebElement from = driver.findElement(By.cssSelector("select#from-city"));
            from.click();
            from.sendKeys("Hyderabad", Keys.ENTER);

            WebElement to = driver.findElement(By.cssSelector("select#to-city"));
            Select s = new Select(to);
            s.selectByValue("Chennai");
            //Thread.sleep(2000);

            WebElement swap = driver.findElement(By.cssSelector("button#swap-cities"));
            swap.click();
            //Thread.sleep(2000);
            swap.click();


//        WebElement date = driver.findElement(By.cssSelector("input#travel-date"));
//        date.click();
//        date.sendKeys("30112026");
            //input#travel-date

            WebElement date = driver.findElement(By.cssSelector("input#travel-date"));

            JavascriptExecutor j = (JavascriptExecutor) driver;

            j.executeScript(
                    "arguments[0].value = '2026-11-30';",
                    date
            );
            //Thread.sleep(2000);

            j.executeScript(
                    "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                    date
            );

//        WebElement tomorrow = driver.findElement(By.xpath("//button[text()='Tomorrow']"));
//tomorrow.click();
            //button[text()='Tomorrow']
            //button[text()='Search buses']

            WebElement buses = driver.findElement(By.xpath("//button[text()='Search buses']"));
            buses.click();

            WebElement evening = driver.findElement(By.cssSelector("input#time-evening"));
            evening.click();

            WebElement ac = driver.findElement(By.cssSelector("input#type-ac"));
            ac.click();
            WebElement sleeper = driver.findElement(By.cssSelector("input#type-sleeper"));
            sleeper.click();

            WebElement seat = driver.findElement(By.xpath("//a[text()='Select seats']"));

            seat.click();
            WebElement l2 = driver.findElement(By.xpath("//button[text()='L2']"));
            l2.click();
//        WebElement l3 = driver.findElement(By.xpath("//button[text()='L3']"));
//        l3.click();
            WebElement l4 = driver.findElement(By.xpath("//button[text()='U2']"));
            l4.click();
//        WebElement l5 = driver.findElement(By.xpath("//button[text()='U3']"));
//        l5.click();
//        WebElement l6 = driver.findElement(By.xpath("//button[text()='U9']"));
//        l6.click();

            WebElement  boarding_point = driver.findElement(By.cssSelector("select#boarding-point"));
            Select b = new Select(boarding_point);
            b.selectByValue("Miyapur");


            WebElement dro = driver.findElement(By.cssSelector("select#dropping-point"));
            Select d = new Select(dro);
            d.selectByValue("Madhavaram");
            //select#dropping-point
            //button[text()='L2']
            //Select seats
            js.executeScript("window.scrollBy(0,300)");

            WebElement continue_book = driver.findElement(By.cssSelector("button#continue-booking"));
            continue_book.click();

            WebElement name_1 = driver.findElement(By.cssSelector("input#pname-1"));
            name_1.sendKeys("Rahul");
            WebElement age_1 = driver.findElement(By.cssSelector("input#page-1"));
            age_1.sendKeys("23");
            //Thread.sleep(1000);
            WebElement gender_1 = driver.findElement(By.cssSelector("select#pgender-1"));
            Select g = new Select(gender_1);
            g.selectByVisibleText("Male");
            WebElement name_2 = driver.findElement(By.cssSelector("input#pname-2"));
            name_2.sendKeys("Neha");
            WebElement age_2 = driver.findElement(By.cssSelector("input#page-2"));
            age_2.sendKeys("19");
            WebElement gender_2 = driver.findElement(By.cssSelector("select#pgender-2"));
            Select t = new Select(gender_2);
            t.selectByVisibleText("Female");
            js.executeScript("window.scrollBy(0,300)");

            WebElement contact = driver.findElement(By.cssSelector("input#contact-mobile"));
            contact.sendKeys("9576897543");
            WebElement email = driver.findElement(By.cssSelector("input#contact-email"));
            email.sendKeys("trip234@gmail.com");
//input#contact-mobile
            //input#contact-email
            WebElement update = driver.findElement(By.cssSelector("input#whatsapp-updates"));
            update.click();
            //input#whatsapp-updates
            WebElement upi = driver.findElement(By.cssSelector("input#pay-upi"));
            upi.click();
            //input#pay-upi
            //input#upi-id

            WebElement upi_id = driver.findElement(By.cssSelector("input#upi-id"));
            upi_id.sendKeys("mytripsucessufull@icici");


            WebElement terms = driver.findElement(By.cssSelector("input#accept-terms"));
            terms.click();

            WebElement pay = driver.findElement(By.cssSelector("button#pay-now"));
            pay.click();


            WebElement download = driver.findElement(By.cssSelector("button#download-ticket"));
            download.click();

            WebElement list = driver.findElement(By.cssSelector("a#view-bookings"));
            list.click();

            //Thread.sleep(3000);
            WebElement hostel = driver.findElement(By.xpath("//a[@href='hotels.html']"));
            hostel.click();

            WebElement chennai = driver.findElement(By.xpath("//a[@href='hotel-list.html?city=Chennai']"));
            chennai.click();


            WebElement hotel = driver.findElement(By.cssSelector("input#kind-hotel"));
            hotel.click();
            WebElement star = driver.findElement(By.cssSelector("input#star-5"));
            star.click();
            WebElement sort = driver.findElement(By.cssSelector("select#hotel-sort"));
            Select by = new Select(sort);
            by.selectByValue("rating");
//        list.click();

            WebElement marine = driver.findElement(By.xpath("//a[@href='hotel.html?id=H001']"));
            marine.click();

            js.executeScript("window.scrollBy(0,300)");

            WebElement suite = driver.findElement(By.xpath("(//button[@class='btn primary room-select'])[3]"));
            suite.click();

            //(//button[@class='btn primary room-select'])[3]
            WebElement guest_name = driver.findElement(By.cssSelector("input#guest-name"));
            guest_name.sendKeys("rahul");
            WebElement guest_age = driver.findElement(By.cssSelector("input#guest-age"));
            guest_age.sendKeys("45");
            WebElement guest_email = driver.findElement(By.cssSelector("input#guest-email"));
            guest_email.sendKeys("rahulofficial@gmail.com");
            WebElement guest_mobile = driver.findElement(By.cssSelector("input#guest-mobile"));
            guest_mobile.sendKeys("9569367847");
            WebElement city = driver.findElement(By.cssSelector("input#guest-city"));
            city.sendKeys("Pune");
            WebElement guest_id = driver.findElement(By.cssSelector("select#guest-id"));
            Select id = new Select(guest_id);
            id.selectByValue("driving");
            WebElement breakfast = driver.findElement(By.cssSelector("input#add-breakfast"));
            breakfast.click();
            WebElement check_in = driver.findElement(By.cssSelector("input#early-checkin"));
            check_in.click();
            WebElement terms1 = driver.findElement(By.cssSelector("input#guest-terms"));
            terms1.click();

            WebElement conform = driver.findElement(By.cssSelector("button#confirm-stay"));
            conform.click();
            WebElement booking = driver.findElement(By.cssSelector("a#view-bookings"));
            booking.click();
//        WebElement terms1 = driver.findElement(By.cssSelector("input#guest-terms"));
//        WebElement terms1 = driver.findElement(By.cssSelector("input#guest-terms"));
//        WebElement terms1 = driver.findElement(By.cssSelector("input#guest-terms"));

//button#confirm-stay

            //select#guest-id
//a[@href="hotel-list.html?city=Chennai"]
            //a[@href='hotels.html']
//input#kind-hotel
            //a#view-bookings

            //download-ticket

//button#pay-now
//accept-terms
            //input#pname-1
            //input#page-1
            //select#pgender-1

        }
    }

