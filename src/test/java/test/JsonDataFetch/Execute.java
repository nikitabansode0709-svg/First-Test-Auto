package test.JsonDataFetch;

//import io.github.bonigarcia.wdm.WebDriverManager;
import test.JsonDataFetch.LoginData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


    public class Execute {
        public static void main(String[] args) {


            // 1. Fetch JSON data using the utility path
            String jsonPath = "src/test/resources/testData.json";

            LoginData data = JsonReader.getLoginData(jsonPath);

            // 2. Setup Selenium WebDriver
           // WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            try {
                // 3. Drive UI using extracted JSON values
                driver.get(data.getUrl());

                // Example selectors (Adjust according to your target website DOM)
                driver.findElement(By.id("username")).sendKeys(data.getUsername());
                driver.findElement(By.id("password")).sendKeys(data.getPassword());
                driver.findElement(By.id("submit")).click();

                System.out.println("Test successfully executed using JSON data inputs.");
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                // 4. Teardown
                driver.quit();
            }
        }
    }


