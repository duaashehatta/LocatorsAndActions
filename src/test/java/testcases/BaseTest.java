package testcases;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected Faker fake;

    @BeforeMethod
    public void setup () {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.automationexercise.com/");
        driver.navigate("https://www.automationexercise.com/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        fake = new Faker();

    }

    @AfterMethod
    public void finish() {
        driver.close();

    }
}
