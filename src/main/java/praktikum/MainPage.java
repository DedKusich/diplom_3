package praktikum;

import io.qameta.allure.Step;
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
    private final By bunsHeader = By.xpath("//h2[text()='Булки']");
    private final By saucesHeader = By.xpath("//h2[text()='Соусы']");
    private final By fillingsHeader = By.xpath("//h2[text()='Начинки']");
    private final By pageTitle = By.xpath("//h1[text()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        open(BASE_URL + "/");
        waitVisible(pageTitle);
        return this;
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        click(loginButton);
        return new LoginPage(driver);
    }

    @Step("Нажать на 'Личный кабинет'")
    public void clickPersonalAccount() {
        click(personalAccountButton);
    }

    @Step("Нажать на логотип")
    public MainPage clickLogo() {
        click(logo);
        waitVisible(pageTitle);
        return this;
    }

    @Step("Нажать на 'Конструктор'")
    public MainPage clickConstructor() {
        click(constructorButton);
        waitVisible(pageTitle);
        return this;
    }

    @Step("Нажать на таб 'Булки'")
    public void clickBunsTab() {
        click(bunsTab);
    }

    @Step("Нажать на таб 'Соусы'")
    public void clickSaucesTab() {
        click(saucesTab);
    }

    @Step("Нажать на таб 'Начинки'")
    public void clickFillingsTab() {
        click(fillingsTab);
    }

    @Step("Проверить, что активен таб 'Булки'")
    public boolean isBunsTabActive() {
        return driver.findElement(bunsTab).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Проверить, что активен таб 'Соусы'")
    public boolean isSaucesTabActive() {
        return driver.findElement(saucesTab).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Проверить, что активен таб 'Начинки'")
    public boolean isFillingsTabActive() {
        return driver.findElement(fillingsTab).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Проверить, что заголовок 'Булки' виден")
    public boolean isBunsHeaderVisible() {
        return isDisplayed(bunsHeader);
    }

    @Step("Проверить, что заголовок 'Соусы' виден")
    public boolean isSaucesHeaderVisible() {
        return isDisplayed(saucesHeader);
    }

    @Step("Проверить, что заголовок 'Начинки' виден")
    public boolean isFillingsHeaderVisible() {
        return isDisplayed(fillingsHeader);
    }

    @Step("Проверить, что главная страница открыта")
    public boolean isMainPageOpened() {
        return isDisplayed(pageTitle);
    }
}