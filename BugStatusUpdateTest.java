
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class BugStatusUpdateTest {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.bugtrackr.com/login"); // Replace with actual URL
    }

    @Test
    public void testUpdateBugStatus() {
        // Login as admin
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("loginButton")).click();

        // Navigate to bugs list
        driver.findElement(By.linkText("Bugs")).click();

        // Open a bug from the list
        driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]/a")).click();

        // Change bug status to Resolved
        WebElement statusDropdown = driver.findElement(By.id("status"));
        statusDropdown.click();
        driver.findElement(By.xpath("//option[@value='Resolved']")).click();

        // Click Save button
        driver.findElement(By.id("saveButton")).click();

        // Validate status updated message
        WebElement statusMessage = driver.findElement(By.id("statusMessage"));
        assert statusMessage.getText().contains("updated") : "Status update failed";
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
