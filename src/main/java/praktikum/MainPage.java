package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет'] | //a[contains(@href,'/account')]");
    private final By logo = By.cssSelector("a[href='/']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By bunsTab = By.xpath("//span[text()='Булки']/parent::div");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/parent::div");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div");
    private final By activeTab = By.cssSelector("div[class*='tab_tab_type_current'] span");
    private final By bunsHeader = By.xpath("//h2[text()='Булки']");
    private final By saucesHeader = By.xpath("//h2[text()='Соусы']");
    private final By fillingsHeader = By.xpath("//h2[text()='Начинки']");
    private final By pageTitle = By.xpath("//h1[text()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage open() {
        open(BASE_URL + "/");
        waitVisible(pageTitle);
        return this;
    }

    public LoginPage clickLoginButton() {
        click(loginButton);
        return new LoginPage(driver);
    }

    public void clickPersonalAccount() {
        click(personalAccountButton);
    }

    public MainPage clickLogo() {
        click(logo);
        waitVisible(pageTitle);
        return this;
    }

    public MainPage clickConstructor() {
        click(constructorButton);
        waitVisible(pageTitle);
        return this;
    }

    public void clickBunsTab() {
        click(bunsTab);
    }

    public void clickSaucesTab() {
        click(saucesTab);
    }

    public void clickFillingsTab() {
        click(fillingsTab);
    }

    public String getActiveTabText() {
        return getText(activeTab);
    }

    public boolean isBunsTabActive() {
        return "Булки".equals(getActiveTabText());
    }

    public boolean isSaucesTabActive() {
        return "Соусы".equals(getActiveTabText());
    }

    public boolean isFillingsTabActive() {
        return "Начинки".equals(getActiveTabText());
    }

    public boolean isBunsHeaderVisible() {
        return isDisplayed(bunsHeader);
    }

    public boolean isSaucesHeaderVisible() {
        return isDisplayed(saucesHeader);
    }

    public boolean isFillingsHeaderVisible() {
        return isDisplayed(fillingsHeader);
    }

    public boolean isMainPageOpened() {
        return isDisplayed(pageTitle);
    }
}