import common.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;
import page.SecureAreaPage;

public class loginTest extends BaseTest {

    private static final String USER_NAME = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    @Test
    public void testValidLogin() {

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUsernameField(USER_NAME);
        loginPage.setPasswordField(PASSWORD);
        loginPage.clickLoginButton();

        SecureAreaPage secureAreaPage = new SecureAreaPage(getDriver());

        Assert.assertTrue(secureAreaPage.isLogoutButtonPresent());
    }
}
