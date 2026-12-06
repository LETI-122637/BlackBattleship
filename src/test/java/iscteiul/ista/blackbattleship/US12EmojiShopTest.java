package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class US12EmojiShopTest {

    private WebDriver driver;
    private EmojiShopPage emojiShopPage;

    public void setUp(String browser) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        emojiShopPage = new EmojiShopPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void testEmojiShop(String browser) {

        setUp(browser);

        emojiShopPage.open();
        emojiShopPage.acceptConsent();
        emojiShopPage.openShop();
        emojiShopPage.openEmojiShop();

        assertEquals("Emojis",
                emojiShopPage.getBreadcrumbText());
    }
}