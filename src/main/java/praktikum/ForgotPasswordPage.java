package praktikum;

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

    public ForgotPasswordPage open() {
        open(BASE_URL + "/forgot-password");
        waitVisible(pageTitle);
        return this;
    }

    public ForgotPasswordPage setEmail(String email) {
        setValue(emailField, email);
        return this;
    }

    public void clickRestore() {
        click(restoreButton);
    }

    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }

    public boolean isForgotPasswordPageOpened() {
        return isDisplayed(pageTitle);
    }
}
