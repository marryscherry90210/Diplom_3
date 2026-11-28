package stellar.ui;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import org.junit.Test;
import stellar.ui.pages.ConstructorPage;
import stellar.ui.pages.LoginPage;

import static org.junit.Assert.assertTrue;

@Epic("Вход")
public class LoginTest extends UiTest {
    @Test
    public void logsInFromMainPage() {
        verifyLogin(constructor.openLogin());
    }

    @Test
    public void logsInFromPersonalAccount() {
        verifyLogin(constructor.openAccountAsGuest());
    }

    @Test
    public void logsInFromRegistrationForm() {
        verifyLogin(constructor.openLogin().openRegistration().openLogin());
    }

    @Test
    public void logsInFromRecoveryForm() {
        verifyLogin(constructor.openLogin().openRecovery().openLogin());
    }

    private void verifyLogin(LoginPage login) {
        assertTrue("Открылась форма входа", login.isOpen());
        user = new TestUser("StellarQa2026");
        Allure.step("Создать тестового пользователя через API", user::registerForLoginTest);
        ConstructorPage signedIn = Allure.step("Войти через форму", () -> login.signIn(user.email, user.password));
        assertTrue("Авторизованный пользователь видит кнопку «Оформить заказ»", signedIn.canPlaceOrder());
    }
}
