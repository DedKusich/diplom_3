package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;
import praktikum.*;
import tests.helpers.UserGenerator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers")
@Feature("Вход в аккаунт")
public class LoginTest extends BaseTest {

    @Before
    public void createUser() {
        user = UserGenerator.generateRandomUser();
        Response createResponse = userClient.createUser(user);
        assertEquals(HttpStatus.SC_OK, createResponse.statusCode());
        saveToken(createResponse);
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт» на главной")
    @Description("Пользователь может войти, нажав «Войти в аккаунт» на главной странице.")
    public void loginViaMainPageLoginButton() {
        MainPage mainPage = mainPage().open();
        LoginPage loginPage = mainPage.clickLoginButton();

        MainPage afterLogin = loginPage.login(user.email, user.password);

        afterLogin.clickPersonalAccount();
        ProfilePage profile = new ProfilePage(driver);

        assertTrue("После входа должен открыться личный кабинет",
                profile.isProfilePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Неавторизованный пользователь при клике на «Личный кабинет» попадает на форму входа и может авторизоваться.")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = mainPage().open();

        mainPage.clickPersonalAccount();
        LoginPage loginPage = new LoginPage(driver);

        assertTrue("Должна открыться страница входа", loginPage.isLoginPageOpened());

        MainPage afterLogin = loginPage.login(user.email, user.password);

        afterLogin.clickPersonalAccount();
        ProfilePage profile = new ProfilePage(driver);

        assertTrue("После входа должен открыться личный кабинет",
                profile.isProfilePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Со страницы регистрации можно перейти на вход по ссылке «Войти».")
    public void loginViaRegisterFormLink() {
        LoginPage loginPage = registerPage()
                .open()
                .clickLoginLink();

        assertTrue("Должна открыться страница входа", loginPage.isLoginPageOpened());

        MainPage afterLogin = loginPage.login(user.email, user.password);

        afterLogin.clickPersonalAccount();
        ProfilePage profile = new ProfilePage(driver);

        assertTrue("После входа должен открыться личный кабинет",
                profile.isProfilePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Со страницы восстановления пароля можно перейти на вход по ссылке «Войти».")
    public void loginViaForgotPasswordFormLink() {
        LoginPage loginPage = forgotPasswordPage()
                .open()
                .clickLoginLink();

        assertTrue("Должна открыться страница входа", loginPage.isLoginPageOpened());

        MainPage afterLogin = loginPage.login(user.email, user.password);

        afterLogin.clickPersonalAccount();
        ProfilePage profile = new ProfilePage(driver);

        assertTrue("После входа должен открыться личный кабинет",
                profile.isProfilePageOpened());
    }
}
