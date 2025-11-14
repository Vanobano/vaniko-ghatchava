import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Main {
   static WebDriver driver;
    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--maximize");
       driver = new ChromeDriver(options);
   }
    @Test
    public void firstTest() {
        driver.get("https://demoqa.com/automation-practice-form");

        WebElement firstName = driver.findElement(By.id("firstName"));
        WebElement lastName = driver.findElement(By.id("lastName"));
        WebElement email = driver.findElement(By.id("userEmail"));
        WebElement genderMale = driver.findElement(By.xpath("//label[@for='gender-radio-1']"));
        WebElement mobileNumber = driver.findElement(By.id("userNumber"));
        WebElement dateOfBirthInput = driver.findElement(By.id("dateOfBirthInput"));
        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        WebElement hobbiesSports = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-1']"));
        WebElement currentAddress = driver.findElement(By.id("currentAddress"));
        WebElement state = driver.findElement(By.id("state"));
        WebElement city = driver.findElement(By.id("city"));
        WebElement submitBtn = driver.findElement(By.id("submit"));

        firstName.sendKeys("John");
        lastName.sendKeys("Doe");
        email.sendKeys("JohnDoe@gmail.com");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", genderMale);
        genderMale.click();
        mobileNumber.sendKeys("5555846351");


        dateOfBirthInput.click();

        WebElement monthDropdown = driver.findElement(By.className("react-datepicker__month-select"));
        WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));

        Select month = new Select(monthDropdown);
        Select year = new Select(yearDropdown);

        month.selectByVisibleText("November");
        year.selectByVisibleText("2005");

        WebElement day30 = driver.findElement(By.xpath(
                "//div[contains(@class,'react-datepicker__day--030') and not(contains(@class,'outside-month'))]"
        ));
        day30.click();


        subjectInput.sendKeys("Computer Science");
        subjectInput.sendKeys(Keys.ENTER);

        hobbiesSports.click();

        currentAddress.sendKeys("Tbilisi, Muxiani");
        state.click();
        driver.findElement(By.xpath("//div[text()='NCR']")).click();
        city.click();
        driver.findElement(By.xpath("//div[text()='Delhi']")).click();

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        submitBtn.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement modal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg"))
        );
        Assert.assertTrue(modal.isDisplayed());


        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Student Name']/following-sibling::td")).getText(),
                "John Doe"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Student Email']/following-sibling::td")).getText(),
                "JohnDoe@gmail.com"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Gender']/following-sibling::td")).getText(),
                "Male"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Mobile']/following-sibling::td")).getText(),
                "5555846351"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Date of Birth']/following-sibling::td")).getText(),
                "30 November,2005"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Subjects']/following-sibling::td")).getText(),
                "Computer Science"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='Address']/following-sibling::td")).getText(),
                "Tbilisi, Muxiani"
        );
        Assert.assertEquals(
                driver.findElement(By.xpath("//td[text()='State and City']/following-sibling::td")).getText(),
                "NCR Delhi"
        );
    }

    @AfterClass
    public static void tearDownAfterClass() throws Exception {
        driver.quit();
   }
}
