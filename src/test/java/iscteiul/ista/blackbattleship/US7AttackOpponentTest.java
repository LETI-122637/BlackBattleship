package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class US7AttackOpponentTest {

    private WebDriver driver;
    private AttackOpponentPage attackOpponentPage;

    public void setUp(String browser) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        attackOpponentPage = new AttackOpponentPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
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