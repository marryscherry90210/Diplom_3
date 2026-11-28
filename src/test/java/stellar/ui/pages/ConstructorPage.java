package stellar.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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

    public LoginPage openLogin() {
        click(LOGIN);
        return new LoginPage(driver);
    }

    public LoginPage openAccountAsGuest() {
        click(ACCOUNT);
        return new LoginPage(driver);
    }

    public boolean canPlaceOrder() {
        return visible(ORDER).isDisplayed();
    }

    public void select(Section section) {
        click(By.xpath("//div[contains(@class,'tab_tab__')]/span[normalize-space()='"
                + section.label() + "']"));
    }

    public String activeSection(Section expected) {
        wait.until(d -> d.findElement(ACTIVE_TAB).getText().equals(expected.label()));
        return visible(ACTIVE_TAB).getText();
    }
}
