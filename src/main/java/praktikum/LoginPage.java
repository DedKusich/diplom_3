package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");
    private final By pageTitle = By.xpath("//h2[text()='Вход']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        open(BASE_URL + "/login");
        waitVisible(pageTitle);
        return this;
    }

    public LoginPage setEmail(String email) {
        setValue(emailField, email);
        return this;
    }

    public LoginPage setPassword(String password) {
        setValue(passwordField, password);
        return this;
    }

    public MainPage clickLogin() {
        click(loginButton);
        waitForLoadingDisappear();
        return new MainPage(driver);
    }

    public MainPage login(String email, String password) {
        setEmail(email);
        setPassword(password);
        return clickLogin();
    }

    public RegisterPage clickRegisterLink() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    public ForgotPasswordPage clickForgotPasswordLink() {
        click(forgotPasswordLink);
        return new ForgotPasswordPage(driver);
    }

    public boolean isLoginPageOpened() {
        return isDisplayed(pageTitle);
    }
}
