package stellar.ui;

import io.qameta.allure.Allure;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.WebDriver;
import stellar.ui.pages.ConstructorPage;

public abstract class UiTest {
    static final String BASE_URL = System.getProperty("stellar.baseUrl",
            "https://stellarburgers.education-services.ru").replaceAll("/+$", "");
    ConstructorPage constructor;
    TestUser user;
    boolean registrationAttempted;
    private WebDriver driver;

    @Rule
    public final TestWatcher browserInReport = new TestWatcher() {
        @Override
        protected void starting(Description description) {
            Allure.getLifecycle().updateTestCase(result -> {
                result.setName(result.getName() + " [" + Browser.NAME + "]");
                result.setHistoryId(result.getHistoryId() + ":" + Browser.NAME);
            });
            Allure.parameter("Браузер", Browser.NAME);
        }
    };

    @Before
    public void openApp() {
        Allure.step("Открыть конструктор в " + Browser.NAME, () -> {
            driver = Browser.start();
            driver.get(BASE_URL);
            constructor = new ConstructorPage(driver);
        });
    }

    @After
    public void cleanUp() {
        try {
            if (user != null) {
                Allure.step("Удалить тестового пользователя", () -> user.delete(registrationAttempted));
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
