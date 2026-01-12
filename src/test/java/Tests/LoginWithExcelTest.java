package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoggedInPage;
import Pages.LoginPage;
import Pages.PracticePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginWithExcelTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        homePage = new HomePage();
        practicePage = new PracticePage();
        loginPage = new LoginPage();
        loggedInPage = new LoggedInPage();
    }

    @Test
    public void logInTest() {

        String validUsername = excelReader.getStringData("LoginData", 1, 0);
        String validPassword = excelReader.getStringData("LoginData", 1, 1);

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginpageButton();
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loggedInPage.textMessage.isDisplayed());
        Assert.assertTrue(loggedInPage.logOutButton.isDisplayed());

    }

    @Test
    public void logInWithInvalidCredentials() {

        String invalidUsername = String.valueOf(excelReader.getIntegerData("LoginData", 1, 2));
        String invalidPassword = String.valueOf(excelReader.getIntegerData("LoginData", 1,3));

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginpageButton();
        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
    }

}
