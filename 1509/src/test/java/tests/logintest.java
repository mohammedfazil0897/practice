package tests;

import org.testng.annotations.Test;

import Utils.ConfigReader;
import pages.loginpage;

public class logintest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");

        driver.get(baseUrl);
//        Reporter.log("Navigated to: " + baseUrl, true);

        loginpage loginPage = new loginpage(driver);
        loginPage.login(username, password);

//        String flashMessage = loginPage.getFlashMessage();
//        Reporter.log("Flash Message: " + flashMessage, true);

//        Assert.assertTrue(flashMessage.contains("You logged into a secure area!"),
//                "Expected login success message not found.");
    }
}
