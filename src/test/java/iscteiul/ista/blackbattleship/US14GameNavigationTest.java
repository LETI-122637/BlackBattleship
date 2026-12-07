package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class US14GameNavigationTest {

    private WebDriver driver;
    private GameNavigationPage page;

    public void setUp(String browser) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        page = new GameNavigationPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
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