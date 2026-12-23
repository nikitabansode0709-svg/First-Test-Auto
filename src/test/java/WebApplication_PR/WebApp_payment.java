package WebApplication_PR;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class WebApp_payment {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("file:///C:/Users/ASUS/Downloads/PayFlow_Lab_Updated.html");

        //-------------------Login
        WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
        username.sendKeys("admin");

        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        password.sendKeys("admin123");

        WebElement SignIn = driver.findElement(By.xpath("//button[text()='Sign in to workspace →']"));
        SignIn.click();


        //------------------Create transaction
        WebElement currency = driver.findElement(By.xpath("//select[@id='currency']"));
        Select select = new Select(currency);
        select.selectByVisibleText("INR");

        WebElement createbtn = driver.findElement(By.xpath("//div[@data-page='create']"));
        createbtn.click();

        WebElement ammount  = driver.findElement(By.xpath("//input[@id='amount']"));
        ammount.sendKeys("2000");

        WebElement deptorAcc = driver.findElement(By.xpath("//input[@id='debtorAccount']"));
        deptorAcc.click();
        deptorAcc.sendKeys("1000000001");
        deptorAcc.sendKeys(Keys.ARROW_DOWN);
        deptorAcc.sendKeys(Keys.ENTER);

        WebElement creditorAcc = driver.findElement(By.xpath("//input[@id='creditorAccount']"));
        creditorAcc.click();
        creditorAcc.sendKeys("1000000003");
        creditorAcc.sendKeys(Keys.ARROW_DOWN);
        creditorAcc.sendKeys(Keys.ENTER);

        Thread.sleep(2000);

        WebElement submitPaym = driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
      //  submitPaym.click();

        //----------------
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
        WebElement validationMsg = driver.findElement(By.xpath("//div[@id='toast']"));
        String actualMsg = validationMsg.getText();
        String expectedMsg = "Payment validated and submitted.";
        Assert.assertEquals(actualMsg,expectedMsg,"Massage is not valid");

        Thread.sleep(2000);

        //-----------------------validation workflow

        Actions act = new Actions(driver);
        act.sendKeys(Keys.PAGE_UP).perform();

        Thread.sleep(2000);

        // 1 CDB status / Account Lookup
        WebElement forceTransaction = driver.findElement(By.xpath("//button[@id='advanceBtn']"));
        forceTransaction.click();

        // 2 Balance Enquiry
        WebElement debtorBalance = driver.findElement(By.xpath("//div[@class='notice ']//strong[1]"));
        String dpBalance = debtorBalance.getText();
        dpBalance = dpBalance.replace("₹", "").replace(",", "").trim();
        double valueDp = Double.parseDouble(dpBalance);

        WebElement paymentBalance = driver.findElement(By.xpath("//div[@class='notice ']//strong[2]"));
        String paymentB = paymentBalance.getText();
        paymentB = paymentB.replace("₹", "").replace(",", "").trim();
        double valuepayment = Double.parseDouble(paymentB);

        WebElement forceBi = driver.findElement(By.xpath("//button[text()='Force BI →']"));

        Thread.sleep(5000);
        if (valueDp>valuepayment) {
            forceBi.click();
        }
        else {
            System.out.println("Amount is large than balance money");
        }

        Thread.sleep(5000);

        // 3 Fraud screening
        WebElement forcefraud = driver.findElement(By.xpath("//button[text()='Force Fraud →']"));
        forcefraud.click();

        // 4 compliances
        WebElement forceompliaances = driver.findElement(By.xpath("//button[text()='Force Compliance →']"));
        forceompliaances.click();

        // 5 wait posting
        WebElement waitPostong = driver.findElement(By.xpath("//button[text()='Force MP Wait →']"));
        waitPostong.click();

        // 6 Ack web
        WebElement ack_btn =driver.findElement(By.xpath("//button[text()='Force Ack →']"));
        //ack_btn.click();
        act.click(ack_btn).perform();

        // payment validation
        WebElement payment_compMsg = driver.findElement(By.xpath("//div[@style='text-align:center;padding:20px']//h3"));
        String paymentComMsg = payment_compMsg.getText();
        String expected_msg = "Payment Complete";

//        System.out.println(paymentComMsg);
//        System.out.println(expected_msg);

        Assert.assertEquals(paymentComMsg,expected_msg);

        //iso 20022 validation

        WebElement isobtn = driver.findElement(By.xpath("//div[@data-page='xml']"));
        isobtn.click();

        WebElement detailspayment = driver.findElement(By.xpath("//div[@style='box-shadow:none;margin:0'][1]"));
        String details = detailspayment.getText();
        System.out.println(details);








    }
}
