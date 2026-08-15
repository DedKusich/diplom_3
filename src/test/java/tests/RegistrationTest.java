package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import praktikum.*;
import tests.helpers.UserGenerator;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers")
@Feature("Регистрация")
public class RegistrationTest extends BaseTest {

    @Before
    public void createUser() {
        user = UserGenerator.generateRandomUser();
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Пользователь может зарегистрироваться с валидными данными (пароль ≥ 6 символов). После регистрации происходит редирект на страницу входа.")
    public void successfulRegistration() {

        LoginPage loginPage = registerPage()
                .open()
                .register(user.name, user.email, user.password);

        assertTrue("После успешной регистрации должен открыться экран входа",
                loginPage.isLoginPageOpened());
    }

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем")
    @Description("При вводе пароля короче 6 символов отображается сообщение «Некорректный пароль».")
    public void registrationWithShortPasswordShowsError() {

        RegisterPage registerPage = registerPage()
                .open()
                .setName(user.name)
                .setEmail(user.email)
                .setPassword("12");

        registerPage.clickRegister();

        assertTrue("Должно появиться сообщение «Некорректный пароль»",
                registerPage.isIncorrectPasswordErrorVisible());
    }
}
