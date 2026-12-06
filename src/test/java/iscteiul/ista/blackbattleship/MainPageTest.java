package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainPageTest {

    private WebDriver driver;
    private MainPage mainPage;

    public void setUp(String browser) {

        Logger.getLogger("org.openqa.selenium")
                .setLevel(Level.SEVERE);

        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
        mainPage.closePopUp();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void search(String browser)
            throws InterruptedException {

        setUp(browser);

        Thread.sleep(3000);

        mainPage.searchButton.click();

        WebElement searchField = driver.findElement(
                By.cssSelector("[data-test-id='search-input']"));

        searchField.sendKeys("Selenium");

        WebElement submitButton = driver.findElement(
                By.cssSelector("button[data-test='full-search-button']"));

        submitButton.click();

        WebElement searchPageField = driver.findElement(
                By.cssSelector("input[data-test-id='search-input']"));

        assertEquals("Selenium",
                searchPageField.getAttribute("value"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void toolsMenu(String browser) {

        setUp(browser);

        mainPage.toolsMenu.click();

        WebElement menuPopup = driver.findElement(
                By.cssSelector("div[data-test='main-submenu']"));

        assertTrue(menuPopup.isDisplayed());
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "chrome"})
    public void navigationToAllTools(String browser) {

        setUp(browser);

        mainPage.seeDeveloperToolsButton.click();
        mainPage.findYourToolsButton.click();

        assertTrue(driver.getCurrentUrl().contains("/products/"));

        assertEquals(
                "All Developer Tools and Products by JetBrains",
                driver.getTitle());
    }
}