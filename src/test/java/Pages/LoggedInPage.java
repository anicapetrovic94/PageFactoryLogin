package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoggedInPage extends BaseTest {

    public LoggedInPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy (linkText = "Log out")
    public WebElement logOutButton;

    @FindBy (className = "post-title")
    public WebElement textMessage;

    // ---------------
}
