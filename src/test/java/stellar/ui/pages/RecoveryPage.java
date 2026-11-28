package stellar.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class RecoveryPage extends Page {
    private static final By LOGIN = By.cssSelector("main a[href='/login']");

    public RecoveryPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage openLogin() {
        click(LOGIN);
        return new LoginPage(driver);
    }
}
