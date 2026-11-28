package stellar.ui;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;
import java.util.Locale;

final class Browser {
    static final String NAME = System.getProperty("browser", "chrome").toLowerCase(Locale.ROOT);

    private Browser() {
    }

    static WebDriver start() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }

        ChromeDriver driver;
        switch (NAME) {
            case "chrome":
                String binary = System.getProperty("chrome.binary");
                if (binary != null) {
                    options.setBinary(binary);
                }
                driver = new ChromeDriver(options);
                break;
            case "yandex":
                options.setBinary(requiredFile("yandex.binary"));
                ChromeDriverService service = new ChromeDriverService.Builder()
                        .usingDriverExecutable(requiredFile("yandex.driver"))
                        .usingAnyFreePort()
                        .build();
                driver = new ChromeDriver(service, options);
                break;
            default:
                throw new IllegalArgumentException("Выберите -Dbrowser=chrome или -Dbrowser=yandex");
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(25));
        return driver;
    }

    private static File requiredFile(String property) {
        String path = System.getProperty(property, "");
        File file = new File(path);
        if (!file.isFile()) {
            throw new IllegalArgumentException("Укажите путь к существующему файлу через -D" + property);
        }
        return file;
    }
}
