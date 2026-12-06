
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class US13VirtualCoinsTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testVirtualCoins() {

        driver.get("https://papergames.io/pt-br/");

        try {
            WebDriverWait consentWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            consentWait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[normalize-space()='Consent']")))
                    .click();

        } catch (TimeoutException e) {
            // Consentimento não apresentado
        }

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Loja"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".box-shadow-1:nth-child(1) h3")))
                .click();

        assertEquals("Moedas", wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.cssSelector(".xng-breadcrumb-trail")))
                .getText());
    }
}

