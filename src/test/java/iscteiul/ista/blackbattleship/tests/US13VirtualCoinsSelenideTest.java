
package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.pages.VirtualCoinsSelenidePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class US13VirtualCoinsSelenideTest {

    private VirtualCoinsSelenidePage virtualCoinsPage;

    public void setUp(String browser) {
        Configuration.browser = browser;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        virtualCoinsPage = new VirtualCoinsSelenidePage();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void testVirtualCoins(String browser) {

        setUp(browser);

        virtualCoinsPage.open();
        virtualCoinsPage.acceptConsent();
        virtualCoinsPage.openShop();
        virtualCoinsPage.openVirtualCoins();

        assertEquals("Moedas",
                virtualCoinsPage.getBreadcrumbText());
    }
}
