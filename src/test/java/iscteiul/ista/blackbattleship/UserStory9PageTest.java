package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

public class UserStory9PageTest {
    private WebDriver driver;
    private UserStory9Page page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new UserStory9Page(driver);
    }

    @Test
    public void testTournaments() {
        page.clickTournaments();
        assertTrue(page.isTournamentsPage(), "A página de torneios não carregou.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}