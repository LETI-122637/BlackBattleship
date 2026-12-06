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
 * Classe de testes em Selenide para a US8 - Criar um Torneio.
 */
public class UserStory8SelenideTest {

    private UserStory8SelenidePage userStory8Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1523x693";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://papergames.io/pt-br/");
        userStory8Page = page(UserStory8SelenidePage.class);
    }

    @Test
    @DisplayName("US8 (Selenide) - Criar um Torneio")
    public void testNavigateToCreateTournament() {
        userStory8Page.selectBattleshipGame();
        userStory8Page.clickCreateTournamentButton();
        userStory8Page.getCreateTournamentHeading().shouldHave(text("Criação do torneio"));
    }
}