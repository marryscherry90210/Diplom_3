package stellar.ui;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import stellar.ui.pages.LoginPage;
import stellar.ui.pages.RegistrationPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@Epic("Регистрация")
public class RegistrationTest extends UiTest {
    @Test
    @DisplayName("Регистрация с паролем из шести символов")
    @Description("Новый пользователь регистрируется через UI и входит под созданной учётной записью.")
    public void acceptsPasswordWithSixCharacters() {
        user = new TestUser(6);
        RegistrationPage form = constructor.openLogin().openRegistration();
        user.markRegistrationAttempted();
        form.submit(user);

        LoginPage login = form.loginAfterSubmission();
        assertTrue("После регистрации открылась форма входа", login.isOpen());
        user.markRegistrationConfirmed();
        assertTrue("Новый пользователь может войти", login.signIn(user).canPlaceOrder());
    }

    @Test
    @DisplayName("Отклонение пароля из пяти символов")
    @Description("Форма показывает ошибку «Некорректный пароль».")
    public void rejectsPasswordWithFiveCharacters() {
        user = new TestUser(5);
        RegistrationPage form = constructor.openLogin().openRegistration();
        user.markRegistrationAttempted();
        form.submit(user);

        assertEquals("Некорректный пароль", form.passwordError());
    }
}
