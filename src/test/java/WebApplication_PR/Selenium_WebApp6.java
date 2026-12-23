package WebApplication_PR;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Selenium_WebApp6 {

    public static void main(String[] args) throws InterruptedException {

        // Asana Project Management

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://asana.com/");

      // Thread.sleep(5000);

        //----------Login - Part 1

        WebElement LoginClick = driver.findElement(By.xpath("(//a[@href='https://app.asana.com/-/login'])[1]"));
        LoginClick.click();

      // Thread.sleep(2000);
        WebElement username = driver.findElement(By.xpath("//input[@autocomplete='username']"));
        username.sendKeys("ss20if031@gmail.com");

      // Thread.sleep(2000);
        WebElement continueButton1 = driver.findElement(By.xpath("//div[text()='Continue']"));
        continueButton1.click();

      // Thread.sleep(2000);
        WebElement password = driver.findElement(By.xpath("//input[@autocomplete='current-password']"));
        password.sendKeys("Bansode@@123#");

      // Thread.sleep(2000);
        WebElement continueButton2 = driver.findElement(By.xpath("//div[@data-testid='PrimaryButton']"));
        continueButton2.click();

      // Thread.sleep(5000);


        //-----------create option part 2---------------------------------------------

        // Create option - Part 2-------------------------------------------------------

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement create = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space(text())='Create']")
                )
        );
        create.click();
//        WebElement create = driver.findElement(By.xpath("//span[text()='Create']"));
//        create.click();

      // Thread.sleep(3000);
//
        WebElement project = driver.findElement(By.xpath("//span[text()='Project']"));
        project.click();

      // Thread.sleep(3000);

        WebElement BlankPro = driver.findElement(By.xpath("//div[text()='Blank project']"));
        BlankPro.click();

      // Thread.sleep(2000);

        WebElement ProjectName = driver.findElement(By.xpath("//input[@id='new_project_dialog_content_name_input']"));
        ProjectName.sendKeys("QA Automation Project");

      // Thread.sleep(2000);

        WebElement ProjContiButt = driver.findElement(By.xpath("(//div[@data-testid='PrimaryButton'])[3]"));
        ProjContiButt.click();

      // Thread.sleep(2000);

        //popular select-----------------------------------------------------------------

        WebElement showmore = driver.findElement(By.xpath("//div[@class='BlankProjectCustomizeViewsForm-showMore']"));
        showmore.click();

        WebElement PopularGantt = driver.findElement(By.xpath("//h6[text()='Gantt']"));
        PopularGantt.click();

      // Thread.sleep(2000);

        WebElement PopularCalender = driver.findElement(By.xpath("//h6[text()='Calendar']"));
        PopularCalender.click();

      // Thread.sleep(2000);

        WebElement PopularPage = driver.findElement(By.xpath("//h6[text()='Page']"));
        PopularPage.click();

      // Thread.sleep(2000);

        WebElement PopularWorkload = driver.findElement(By.xpath("//h6[text()='Workload']"));
        PopularWorkload.click();

      // Thread.sleep(2000);

        WebElement PopularTimesheet = driver.findElement(By.xpath("//h6[text()='Timesheets']"));
        PopularTimesheet.click();

      // Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor)driver;

        WebElement CreateProject = driver.findElement(By.xpath("(//div[@data-testid='PrimaryButton'])[3]"));
       // js.executeScript("arguments[0].scrollIntoView(true);",CreateProject);
       // js.executeScript("window.scrollBy(0,800)");

        Actions act = new Actions(driver);
        //act.scrollByAmount(0,1000).click().build().perform();
       CreateProject.click();

      // Thread.sleep(3000);


        // ----------------- Add task  Part 3
        WebElement AddTask = driver.findElement(By.xpath("//div[@data-testid='SecondaryButton']"));
        AddTask.click();

      // Thread.sleep(2000);

        WebElement TaskText = driver.findElement(By.xpath("//textarea[@aria-label='Task name']"));
        TaskText.sendKeys("Verify Login Functionality");
        TaskText.click();

      // Thread.sleep(2000);

        //--------------------Assign field Part 4

        WebElement Assign = driver.findElement(By.xpath("(//div[@class='AssigneeWithNameDisplayButton SpreadsheetAssigneeCell-assigneeDisplay'])[1]"));
        Assign.click();

      // Thread.sleep(2000);

      //  Actions act = new Actions(driver);

        WebElement AssignSelect = driver.findElement(By.xpath("//div[@data-testid='TypeaheadScrollable-contents--noPointerEvents']"));
     //   AssignSelect.click();
        act.click(AssignSelect).perform();

      // Thread.sleep(2000);

        //---------------------------Due date Part 5

        WebElement calender = driver.findElement(By.xpath("//div[@class='SpreadsheetMutableDateCell-dueDateDisplay']//div"));     //div[@data-testid='spreadsheet-mutable-date-cell']          //div[@class='PlaceholderWithPlusIcon-container']
       // calender.click();
        act.click(calender).perform();

       Thread.sleep(1000);

        WebElement dueDate = driver.findElement(By.xpath("//input[@placeholder='Due date']"));
        dueDate.sendKeys("11/25/2026");

      // Thread.sleep(2000);

        WebElement clcikTask = driver.findElement(By.xpath("//div[@class='SpreadsheetGridTaskNameAndDetailsCellGroup-detailsButtonClickArea']"));
        clcikTask.click();

      // Thread.sleep(2000);

        //-----------------------change task name part 6

        WebElement textArea = driver.findElement(By.xpath("//textarea[@aria-label='Task Name']"));
        textArea.click();
        textArea.clear();
      // Thread.sleep(1000);
        textArea.sendKeys("Verify Search Functionality");

      // Thread.sleep(2000);

//        JavascriptExecutor js = (JavascriptExecutor)driver;

        //-------------------------Discription part 7

        WebElement description = driver.findElement(By.xpath("//div[@aria-label='Description']"));
        js.executeScript("arguments[0].scrollIntoView(true);",description);

        description.click();
        description.sendKeys("Search functionality is a system feature that allows users to locate " +
                "specific information, files, or products within a database, website, or application using keywords, " +
                "filters, or advanced queries.");

      // Thread.sleep(2000);


        //----------------------sub task add part 8
//        WebElement sub_task = driver.findElement(By.xpath("//div[@aria-label='Add subtask']"));
//    //    sub_task.click();
//        act.click(sub_task);
//
//      // Thread.sleep(2000);
//
//        WebElement sub_text = driver.findElement(By.xpath("(//textarea[@aria-label='Task Name'])[2]"));
//        act.doubleClick(sub_text).perform();
//        sub_text.sendKeys("Search valid data ");


        //-------------------------- add comment part 8
        WebElement comment = driver.findElement(By.xpath("(//p[@class='ProsemirrorEditor-paragraph'])[2]"));
        comment.click();
        comment.sendKeys("Work assigned !!! ");

      // Thread.sleep(2000);

        WebElement commentbutton = driver.findElement(By.xpath("//div[@aria-label='Comment']"));
        commentbutton.click();

     // Thread.sleep(2000);

        WebElement closeTab = driver.findElement(By.xpath("//div[@aria-label='Close details']"));
        closeTab.click();
      // Thread.sleep(2000);


        //---------------------Search field part 9

        //  WebElement search = driver.findElement(By.xpath("//div[@aria-label='Search this view']"));
        WebElement search = driver.findElement(By.xpath("//div[@aria-label='Search']"));
        search.click();

        WebElement search_input = driver.findElement(By.xpath("//input[@placeholder='Search']"));
        search_input.sendKeys("Verify Search Functionality",Keys.ENTER);
        Thread.sleep(2000);

       // search.click();

     //  Thread.sleep(2000);

//        WebElement searchText = driver.findElement(By.xpath("(//input[@type='text'])[2]"));
//        searchText.sendKeys("Verify Search Functionality");

      // Thread.sleep(2000);

 //----------------------------Logout part 10
        WebElement account = driver.findElement(By.xpath("(//div[@data-testid='avatar-themeable-presentation'])[1]"));
        account.click();

      // Thread.sleep(2000);

        WebElement logout = driver.findElement(By.xpath("(//div[@role='menuitem'])[8]"));
        logout.click();

      // Thread.sleep(2000);











    }
}
