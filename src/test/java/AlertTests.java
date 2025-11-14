import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertTests {

    WebDriver driver;

    @BeforeMethod
    public void Start() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    @Test
    public void testAlert() {
        driver.findElement(By.linkText("Alert with Textbox")).click();
        driver.findElement(By.cssSelector("button.btn.btn-info")).click();

        Alert alertBox = driver.switchTo().alert();
        String fullName = "Vaniko Ghatchava";
        alertBox.sendKeys(fullName);
        alertBox.accept();

        String output = driver.findElement(By.id("demo1")).getText();
        Assert.assertTrue(output.contains(fullName), "Provided name was not shown in the result text!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}