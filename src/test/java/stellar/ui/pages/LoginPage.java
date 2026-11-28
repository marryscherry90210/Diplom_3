package stellar.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class LoginPage extends Page {
    private static final By TITLE = By.xpath("//h2[normalize-space()='Вход']");
    private static final By EMAIL = By.cssSelector("form input[name='name']");
    private static final By PASSWORD = By.cssSelector("form input[type='password']");
    private static final By SUBMIT = By.xpath("//form//button[normalize-space()='Войти']");
    private static final By REGISTER = By.cssSelector("main a[href='/register']");
    private static final By RECOVERY = By.cssSelector("main a[href='/forgot-password']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpen() {
        wait.until(ExpectedConditions.urlMatches(".*/login/?$"));
        return visible(TITLE).isDisplayed();
    }

    public ConstructorPage signIn(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(SUBMIT);
        return new ConstructorPage(driver);
    }

    public RegistrationPage openRegistration() {
        click(REGISTER);
        return new RegistrationPage(driver);
    }

    public RecoveryPage openRecovery() {
        click(RECOVERY);
        return new RecoveryPage(driver);
    }
}
