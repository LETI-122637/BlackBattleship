
package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.pages.EmojiShopSelenidePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class US12EmojiShopSelenideTest {

    private EmojiShopSelenidePage emojiShopPage;

    public void setUp(String browser) {
        Configuration.browser = browser;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        emojiShopPage = new EmojiShopSelenidePage();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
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
