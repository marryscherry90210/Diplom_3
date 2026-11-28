# Stellar Burgers — UI-тесты

Откройте `pom.xml` в IntelliJ IDEA. Требуются JDK 11, Maven, Chrome и Яндекс Браузер. Тесты используют Selenium WebDriver, JUnit 4, Page Object и Allure.

```powershell
mvn clean test "-Dbrowser=chrome"
mvn allure:report
mvn clean test "-Dbrowser=yandex" "-Dyandex.binary=C:/path/to/browser.exe" "-Dyandex.driver=C:/path/to/yandexdriver.exe"
mvn allure:report
```

Для Chrome Selenium Manager подбирает драйвер автоматически. Можно указать установленный драйвер через `-Dwebdriver.chrome.driver=C:/path/to/chromedriver.exe` и бинарник через `-Dchrome.binary=C:/path/to/chrome.exe`. Для Яндекс Браузера укажите совместимый [YandexDriver](https://github.com/yandex/YandexDriver/releases). Параметры `-Dheadless=true` и `-Dstellar.baseUrl=https://...` включают запуск без окна и меняют адрес стенда.

Для одного отчёта по обеим сериям запускайте второй прогон без `clean`, затем вызовите `mvn allure:report`. В Allure имя браузера входит в имя теста. Отчёт находится в `target/site/allure-maven-plugin/index.html`, исходные результаты — в `target/allure-results`. Команда `mvn allure:serve` открывает отчёт через локальный HTTP-сервер.
