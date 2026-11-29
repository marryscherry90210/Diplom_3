package stellar.ui.pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.ByteArrayInputStream;
import java.time.Duration;

public final class ConstructorPage extends Page {
    private static final By LOGIN = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private static final By ACCOUNT = By.cssSelector("header a[href='/account']");
    private static final By ORDER = By.xpath("//button[normalize-space()='Оформить заказ']");
    private static final By ACTIVE_TAB = By.cssSelector("div[class*='tab_type_current'] > span");

    public enum Section {
        BUNS("Булки"), SAUCES("Соусы"), FILLINGS("Начинки");

        private final String label;

        Section(String label) {
            this.label = label;
        }

        public String label() {
            return label;
        }
    }

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться готовности конструктора для гостя")
    public void awaitGuestConstructor() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .withMessage("Конструктор не показал активную вкладку и кнопку входа")
                    .until(ExpectedConditions.and(
                            ExpectedConditions.visibilityOfElementLocated(ACTIVE_TAB),
                            ExpectedConditions.elementToBeClickable(LOGIN)));
        } catch (TimeoutException failure) {
            attachGuestPage(failure);
            throw failure;
        }
    }

    @Step("Открыть вход с главной страницы")
    public LoginPage openLogin() {
        try {
            click(LOGIN);
        } catch (TimeoutException failure) {
            attachGuestPage(failure);
            throw failure;
        }
        return new LoginPage(driver);
    }

    private void attachGuestPage(TimeoutException failure) {
        try {
            Allure.addAttachment("Страница при таймауте",
                    "URL: " + driver.getCurrentUrl() + "\nЗаголовок: " + driver.getTitle());
            if (driver instanceof TakesScreenshot) {
                byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Конструктор при таймауте", "image/png",
                        new ByteArrayInputStream(image), ".png");
            }
        } catch (WebDriverException diagnosticFailure) {
            failure.addSuppressed(diagnosticFailure);
        }
    }

    @Step("Открыть личный кабинет без авторизации")
    public LoginPage openAccountAsGuest() {
        click(ACCOUNT);
        return new LoginPage(driver);
    }

    @Step("Проверить наличие кнопки «Оформить заказ»")
    public boolean canPlaceOrder() {
        return visible(ORDER).isDisplayed();
    }

    @Step("Перейти к разделу {section}")
    public void select(Section section) {
        click(By.xpath("//div[contains(@class,'tab_tab__')]/span[normalize-space()='"
                + section.label() + "']"));
    }

    @Step("Определить активный раздел")
    public String currentSection() {
        return visible(ACTIVE_TAB).getText();
    }

    @Step("Дождаться активного раздела {expected}")
    public String activeSection(Section expected) {
        wait.until(d -> d.findElement(ACTIVE_TAB).getText().equals(expected.label()));
        return visible(ACTIVE_TAB).getText();
    }
}
