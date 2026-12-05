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
 * Classe de testes em Selenide para a US10 - Consultar Historico de Partidas.
 */
public class UserStory10SelenideTest {

    private UserStory10SelenidePage userStory10Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1523x693";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("https://papergames.io/pt-br/");
        userStory10Page = page(UserStory10SelenidePage.class);
    }

    @Test
    @DisplayName("US10 (Selenide) - Consultar Historico de Partidas")
    public void testNavigateToMatchHistory() {
        userStory10Page.openHistory();
        userStory10Page.getHistoryHeading().shouldHave(text("Você não está autenticado"));
    }
}