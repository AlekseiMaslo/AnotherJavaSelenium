package page;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public void setUsernameField(String userName) {
        setText(usernameField, userName);
    }

    public void setPasswordField(String userPassword) {
        setText(passwordField, userPassword);
    }

    public void clickLoginButton() {
        clickElement(loginButton);
    }
}
