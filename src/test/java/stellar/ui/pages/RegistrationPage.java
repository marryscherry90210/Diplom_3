package stellar.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellar.ui.TestUser;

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

    @Step("Отправить форму регистрации")
    public void submit(TestUser user) {
        type(NAME, user.name());
        type(EMAIL, user.email());
        type(PASSWORD, user.password());
        click(SUBMIT);
    }

    @Step("Открыть вход из формы регистрации")
    public LoginPage openLogin() {
        click(LOGIN);
        return new LoginPage(driver);
    }

    public LoginPage loginAfterSubmission() {
        return new LoginPage(driver);
    }

    @Step("Прочитать сообщение об ошибке пароля")
    public String passwordError() {
        return visible(PASSWORD_ERROR).getText();
    }
}
