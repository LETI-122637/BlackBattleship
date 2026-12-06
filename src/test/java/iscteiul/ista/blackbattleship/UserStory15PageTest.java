package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

public class UserStory15PageTest {
    private WebDriver driver;
    private UserStory15Page page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new UserStory15Page(driver);
    }

    @Test
    public void testChatPresent() {
        assertTrue(page.isChatPresent(), "A caixa de chat não está visível.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}