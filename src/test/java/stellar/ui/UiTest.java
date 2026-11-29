package stellar.ui;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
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
    @Step("Открыть конструктор")
    public void openApp() {
        driver = Browser.start();
        driver.get(BASE_URL);
        constructor = new ConstructorPage(driver);
        constructor.awaitGuestConstructor();
    }

    @After
    public void cleanUp() {
        try {
            if (user != null) {
                user.deleteIfRegistered();
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
