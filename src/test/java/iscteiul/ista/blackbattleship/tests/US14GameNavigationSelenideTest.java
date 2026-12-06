
package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.pages.GameNavigationSelenidePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class US14GameNavigationSelenideTest {

    private GameNavigationSelenidePage page;

    public void setUp(String browser) {
        Configuration.browser = browser;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        page = new GameNavigationSelenidePage();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void testGameNavigation(String browser) {

        setUp(browser);

        page.open();
        page.openFirstGame();

        page.openChess();

        assertEquals("Jogo de xadrez online",
                page.getGameTitle("Jogo de xadrez online"));

        page.openBattleship();

        assertEquals("Batalha Naval On-line",
                page.getGameTitle("Batalha Naval On-line"));
    }
}
