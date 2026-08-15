package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.*;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers")
@Feature("Конструктор")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("Клик по вкладке «Булки» делает её активной.")
    public void switchToBunsSection() {
        MainPage mainPage = mainPage().open();

        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue("Вкладка «Булки» должна стать активной",
                mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("Клик по вкладке «Соусы» делает её активной.")
    public void switchToSaucesSection() {
        MainPage mainPage = mainPage().open();

        mainPage.clickSaucesTab();

        assertTrue("Вкладка «Соусы» должна стать активной",
                mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("Клик по вкладке «Начинки» делает её активной.")
    public void switchToFillingsSection() {
        MainPage mainPage = mainPage().open();

        mainPage.clickFillingsTab();

        assertTrue("Вкладка «Начинки» должна стать активной",
                mainPage.isFillingsTabActive());
    }
}
