package json_practice;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
public class ReadJson {
    public static void main(String[] args) throws Exception {

        // Read JSON file
        ObjectMapper mapper = new ObjectMapper();

        JsonNode data = mapper.readTree(
//                new File("src/test/java/json_practice/Test_Data.json"));
//"D:\Nikita Bansode\Sheets\TestData.json"
        new File("D:/Nikita Bansode/Sheets/TestData.json"));

        // Read values
        String username = data.get("username").asText();
        String password = data.get("password").asText();
        String url = data.get("url").asText();

        System.out.println(username);
        System.out.println(password);
        System.out.println(url);

        // Selenium
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);

        driver.quit();
    }
}


