package praktikum;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By restoreButton = By.xpath("//button[text()='Восстановить']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By pageTitle = By.xpath("//h2[text()='Восстановление пароля']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        open(BASE_URL + "/forgot-password");
        waitVisible(pageTitle);
        return this;
    }

    @Step("Ввести email: {email}")
    public ForgotPasswordPage setEmail(String email) {
        setValue(emailField, email);
        return this;
    }

    @Step("Нажать кнопку 'Восстановить'")
    public void clickRestore() {
        click(restoreButton);
    }

    @Step("Нажать на ссылку 'Войти'")
    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @Step("Проверить, что страница восстановления пароля открыта")
    public boolean isForgotPasswordPageOpened() {
        return isDisplayed(pageTitle);
    }
}