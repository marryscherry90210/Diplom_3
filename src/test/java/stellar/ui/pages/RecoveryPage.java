package stellar.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class RecoveryPage extends Page {
    private static final By LOGIN = By.cssSelector("main a[href='/login']");

    public RecoveryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть вход из формы восстановления пароля")
    public LoginPage openLogin() {
        click(LOGIN);
        return new LoginPage(driver);
    }
}
