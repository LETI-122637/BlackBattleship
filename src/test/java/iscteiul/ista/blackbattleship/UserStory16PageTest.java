package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

public class UserStory16PageTest {
    private WebDriver driver;
    private UserStory16Page page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new UserStory16Page(driver);
    }

    @Test
    public void testLogout() {
        page.clickProfile();
        assertTrue(page.isLogoutVisible(), "Botão de Logout não encontrado.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}