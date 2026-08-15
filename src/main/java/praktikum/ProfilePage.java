package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    private final By nameField = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath("//label[text()='Логин']/following-sibling::input | //label[text()='Email']/following-sibling::input");
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileLink = By.xpath("//a[text()='Профиль']");
    private final By pageTitle = By.xpath("//a[text()='Профиль' and contains(@class,'Account_link_active')] | //p[contains(text(),'В этом разделе')]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean isProfilePageOpened() {
        return driver.getCurrentUrl().contains("/account") || isDisplayed(logoutButton);
    }

    public String getName() {
        return waitVisible(nameField).getAttribute("value");
    }

    public String getEmail() {
        return waitVisible(emailField).getAttribute("value");
    }

    public LoginPage clickLogout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}
