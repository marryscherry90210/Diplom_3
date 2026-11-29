package stellar.ui;

import org.openqa.selenium.PageLoadStrategy;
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
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                options.setBinary(findFile("yandex.binary",
                        under("LOCALAPPDATA", "Yandex/YandexBrowser/Application/browser.exe"),
                        under("ProgramFiles", "Yandex/YandexBrowser/Application/browser.exe"),
                        under("ProgramFiles(x86)", "Yandex/YandexBrowser/Application/browser.exe")));
                ChromeDriverService service = new ChromeDriverService.Builder()
                        .usingDriverExecutable(findFile("yandex.driver", new File("drivers/yandexdriver.exe")))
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

    private static File under(String environmentVariable, String relativePath) {
        String directory = System.getenv(environmentVariable);
        return directory == null ? null : new File(directory, relativePath);
    }

    private static File findFile(String property, File... defaults) {
        String configuredPath = System.getProperty(property);
        if (configuredPath != null) {
            File configured = new File(configuredPath);
            if (configured.isFile()) {
                return configured;
            }
            throw new IllegalArgumentException("Файл из -D" + property + " не найден: " + configured);
        }
        for (File candidate : defaults) {
            if (candidate != null && candidate.isFile()) {
                return candidate;
            }
        }
        throw new IllegalArgumentException("Укажите путь к существующему файлу через -D" + property);
    }
}
