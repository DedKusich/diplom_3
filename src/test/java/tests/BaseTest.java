package tests;

import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import praktikum.*;

import java.io.File;
import java.nio.file.Paths;
import java.util.UUID;

public abstract class BaseTest {

    protected WebDriver driver;

    // Данные для тестов
    protected static final String VALID_PASSWORD = "123456";
    protected static final String SHORT_PASSWORD = "12345"; // меньше 6 символов
    protected static final String USER_NAME = "Тестовый Пользователь";
    private static final String[] YANDEX_PATHS = {
            System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
            "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
            "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe",
            System.getProperty("user.home") + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe"
    };


    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        if(browser.equals("yandex")) {

            String driverPath = Paths.get("src/main/resources/yandexdriver.exe")
                    .toAbsolutePath().toString();

            System.setProperty("webdriver.chrome.driver", driverPath);

            String binary = findYandexBinary();
            if (binary == null) {
                throw new RuntimeException("Яндекс.Браузер не найден. Укажи путь: -Dyandex.binary=C:\\путь\\к\\browser.exe");
            }
            options.setBinary(binary);

        }
        driver = new ChromeDriver(options);
    }

    private static String findYandexBinary() {
        String custom = System.getProperty("yandex.binary");
        if (custom != null && new File(custom).exists()) {
            return custom;
        }
        for (String path : YANDEX_PATHS) {
            if (new File(path).exists()) {
                return path;
            }
        }
        return null;
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Step("Сгенерировать уникальный email")
    protected String generateEmail() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";
    }

    protected MainPage mainPage() {
        return new MainPage(driver);
    }

    protected LoginPage loginPage() {
        return new LoginPage(driver);
    }

    protected RegisterPage registerPage() {
        return new RegisterPage(driver);
    }

    protected ForgotPasswordPage forgotPasswordPage() {
        return new ForgotPasswordPage(driver);
    }

    protected ProfilePage profilePage() {
        return new ProfilePage(driver);
    }
}