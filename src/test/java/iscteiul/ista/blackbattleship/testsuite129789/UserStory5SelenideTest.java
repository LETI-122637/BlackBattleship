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
 * Classe de testes em Selenide para a US5 - Consultar Regras e Guias da Batalha Naval.
 */
public class UserStory5SelenideTest {

    private UserStory5SelenidePage userStory5Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1523x693";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://papergames.io/pt-br/");
        userStory5Page = page(UserStory5SelenidePage.class);
    }

    @Test
    @DisplayName("US5 (Selenide) - Consultar Regras e Guias")
    public void testNavigateToRulesAndGuides() {
        userStory5Page.selectBattleshipGame();
        userStory5Page.scrollToRulesSection();
        userStory5Page.getRulesHeading().shouldHave(text("Regras"));
    }
}