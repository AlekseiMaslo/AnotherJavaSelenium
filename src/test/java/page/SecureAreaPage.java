package page;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SecureAreaPage extends BasePage {

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//i[text()=' Logout']")
    private WebElement logoutButton;

    public boolean isLogoutButtonPresent() {
        return isDisplayedWithWait(logoutButton);
    }
}
