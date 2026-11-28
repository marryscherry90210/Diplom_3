package stellar.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class RegistrationPage extends Page {
    private static final By NAME = By.xpath("//form//label[normalize-space()='Имя']/following-sibling::input");
    private static final By EMAIL = By.xpath("//form//label[normalize-space()='Email']/following-sibling::input");
    private static final By PASSWORD = By.cssSelector("form input[type='password']");
    private static final By SUBMIT = By.xpath("//form//button[normalize-space()='Зарегистрироваться']");
    private static final By LOGIN = By.cssSelector("main a[href='/login']");
    private static final By PASSWORD_ERROR = By.xpath("//form//*[normalize-space()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void submit(String name, String email, String password) {
        type(NAME, name);
        type(EMAIL, email);
        type(PASSWORD, password);
        click(SUBMIT);
    }

    public LoginPage openLogin() {
        click(LOGIN);
        return new LoginPage(driver);
    }

    public LoginPage loginAfterSubmission() {
        return new LoginPage(driver);
    }

    public String passwordError() {
        return visible(PASSWORD_ERROR).getText();
    }
}
