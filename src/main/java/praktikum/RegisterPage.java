package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By nameField = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By pageTitle = By.xpath("//h2[text()='Регистрация']");
    private final By errorMessage = By.xpath("//p[contains(@class,'input__error') or contains(text(),'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        open(BASE_URL + "/register");
        waitVisible(pageTitle);
        return this;
    }

    public RegisterPage setName(String name) {
        setValue(nameField, name);
        return this;
    }

    public RegisterPage setEmail(String email) {
        setValue(emailField, email);
        return this;
    }

    public RegisterPage setPassword(String password) {
        setValue(passwordField, password);
        return this;
    }

    public void clickRegister() {
        click(registerButton);
        waitForLoadingDisappear();
    }

    public LoginPage register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegister();

        return new LoginPage(driver);
    }

    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isIncorrectPasswordErrorVisible() {
        try {
            String text = getErrorMessage();
            return text != null && text.contains("Некорректный пароль");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRegisterPageOpened() {
        return isDisplayed(pageTitle);
    }
}
