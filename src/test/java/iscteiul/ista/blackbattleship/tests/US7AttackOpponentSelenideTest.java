package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.pages.AttackOpponentSelenidePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class US7AttackOpponentSelenideTest {

    private AttackOpponentSelenidePage attackOpponentPage;

    public void setUp(String browser) {
        Configuration.browser = browser;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 20000;

        attackOpponentPage = page(AttackOpponentSelenidePage.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void testAttackOpponent(String browser) {

        setUp(browser);

        attackOpponentPage.open();
        attackOpponentPage.acceptConsent();
        attackOpponentPage.openBattleship();
        attackOpponentPage.playAgainstRobot();
        attackOpponentPage.enterNickname("Test129807");
        attackOpponentPage.waitForAttack();
        attackOpponentPage.attackOpponent();

        assertEquals("Ataque seu oponente!",
                attackOpponentPage.getAttackText());
    }
}