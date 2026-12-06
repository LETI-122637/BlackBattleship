package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

public class UserStory6PageTest {
    private WebDriver driver;
    private UserStory6Page page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new UserStory6Page(driver);
    }

    @Test
    public void testPlayVsRobot() {
        page.clickPlayVsRobot();
        assertTrue(page.isGameStarted(), "O jogo não iniciou.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}