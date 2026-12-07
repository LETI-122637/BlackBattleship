package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class US13VirtualCoinsTest {

    private WebDriver driver;
    private VirtualCoinsPage virtualCoinsPage;

    public void setUp(String browser) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        virtualCoinsPage = new VirtualCoinsPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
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