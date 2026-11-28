package stellar.ui;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import org.junit.Test;
import stellar.ui.pages.LoginPage;
import stellar.ui.pages.RegistrationPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@Epic("Регистрация")
public class RegistrationTest extends UiTest {
    @Test
    public void acceptsPasswordWithSixCharacters() {
        user = new TestUser("Qa1234");
        RegistrationPage form = constructor.openLogin().openRegistration();
        registrationAttempted = true;
        Allure.step("Зарегистрироваться с паролем из шести символов",
                () -> form.submit(user.name, user.email, user.password));

        LoginPage login = form.loginAfterSubmission();
        assertTrue("После регистрации открылась форма входа", login.isOpen());
        assertTrue("Новый пользователь может войти", login.signIn(user.email, user.password).canPlaceOrder());
    }

    @Test
    public void rejectsPasswordWithFiveCharacters() {
        user = new TestUser("Qa123");
        RegistrationPage form = constructor.openLogin().openRegistration();
        registrationAttempted = true;
        Allure.step("Зарегистрироваться с паролем из пяти символов",
                () -> form.submit(user.name, user.email, user.password));

        assertEquals("Некорректный пароль", form.passwordError());
    }
}
