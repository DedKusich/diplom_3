package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.*;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers")
@Feature("Регистрация")
public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Пользователь может зарегистрироваться с валидными данными (пароль ≥ 6 символов). После регистрации происходит редирект на страницу входа.")
    public void successfulRegistration() {
        String email = generateEmail();

        LoginPage loginPage = registerPage()
                .open()
                .register(USER_NAME, email, VALID_PASSWORD);

        assertTrue("После успешной регистрации должен открыться экран входа",
                loginPage.isLoginPageOpened());
    }

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем")
    @Description("При вводе пароля короче 6 символов отображается сообщение «Некорректный пароль».")
    public void registrationWithShortPasswordShowsError() {
        String email = generateEmail();

        RegisterPage registerPage = registerPage()
                .open()
                .setName(USER_NAME)
                .setEmail(email)
                .setPassword(SHORT_PASSWORD);

        registerPage.clickRegister();

        assertTrue("Должно появиться сообщение «Некорректный пароль»",
                registerPage.isIncorrectPasswordErrorVisible());
    }
}
