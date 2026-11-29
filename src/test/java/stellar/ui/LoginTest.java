package stellar.ui;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import stellar.ui.pages.ConstructorPage;
import stellar.ui.pages.LoginPage;

import static org.junit.Assert.assertTrue;

@Epic("Вход")
public class LoginTest extends UiTest {
    @Before
    public void createUserViaApi() {
        user = new TestUser(12);
        user.registerViaApi();
    }

    @Test
    @DisplayName("Вход с главной страницы")
    @Description("Зарегистрированный пользователь входит через кнопку «Войти в аккаунт».")
    public void logsInFromMainPage() {
        verifyLogin(constructor.openLogin());
    }

    @Test
    @DisplayName("Вход через личный кабинет")
    @Description("Неавторизованный переход в личный кабинет открывает форму входа.")
    public void logsInFromPersonalAccount() {
        verifyLogin(constructor.openAccountAsGuest());
    }

    @Test
    @DisplayName("Вход со страницы регистрации")
    @Description("Ссылка на форме регистрации открывает вход для существующего пользователя.")
    public void logsInFromRegistrationForm() {
        verifyLogin(constructor.openLogin().openRegistration().openLogin());
    }

    @Test
    @DisplayName("Вход со страницы восстановления пароля")
    @Description("Ссылка на форме восстановления пароля открывает вход для существующего пользователя.")
    public void logsInFromRecoveryForm() {
        verifyLogin(constructor.openLogin().openRecovery().openLogin());
    }

    private void verifyLogin(LoginPage login) {
        assertTrue("Открылась форма входа", login.isOpen());
        ConstructorPage signedIn = login.signIn(user);
        assertTrue("Авторизованный пользователь видит кнопку «Оформить заказ»", signedIn.canPlaceOrder());
    }
}
