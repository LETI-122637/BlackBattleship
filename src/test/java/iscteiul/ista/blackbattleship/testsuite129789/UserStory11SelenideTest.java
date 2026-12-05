package iscteiul.ista.blackbattleship.testsuite129789;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Classe de testes em Selenide para a US11 - Consultar Loja de Avatares (Monstros).
 */
public class UserStory11SelenideTest {

    private UserStory11SelenidePage userStory11Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1523x693";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://papergames.io/pt-br/");
        userStory11Page = page(UserStory11SelenidePage.class);
    }

    @Test
    @DisplayName("US11 (Selenide) - Consultar Loja de Avatares (Monstros)")
    public void testNavigateToMonstersShop() {
        userStory11Page.openShop();
        userStory11Page.selectMonstersCategory();
        userStory11Page.getCategoryBreadcrumb().shouldHave(text("Monstros"));
    }
}
