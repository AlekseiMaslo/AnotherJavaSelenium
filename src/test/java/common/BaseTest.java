package common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected static final String URL = "https://the-internet.herokuapp.com/login";

    @BeforeMethod
    public void setUpDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(URL);

    }

    @AfterMethod
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }

    protected WebDriver getDriver() {
        return driver;
    }

}
