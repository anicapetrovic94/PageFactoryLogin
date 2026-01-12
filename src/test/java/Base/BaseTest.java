package Base;

import Pages.HomePage;
import Pages.LoggedInPage;
import Pages.LoginPage;
import Pages.PracticePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTest {

    public static WebDriver driver;
    public HomePage homePage;
    public PracticePage practicePage;
    public LoginPage loginPage;
    public ExcelReader excelReader;
    public LoggedInPage loggedInPage;

    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        excelReader = new ExcelReader("WebTablesData.xlsx");
    }
}
