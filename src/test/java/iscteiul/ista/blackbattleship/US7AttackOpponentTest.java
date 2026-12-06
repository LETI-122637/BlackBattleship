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

public class US7AttackOpponentTest {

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
    public void testAttackOpponent() {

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
                driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".game-item:nth-child(1) .img-fluid")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1")))
                .click();

        try {
            WebDriverWait nicknameWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            nicknameWait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".input-xl")))
                    .sendKeys("Test129807");

            nicknameWait.until(ExpectedConditions.elementToBeClickable(
                            By.cssSelector(".p-3 > .btn")))
                    .click();

        } catch (TimeoutException e) {
            // Nickname já definido
        }

        wait.until(ExpectedConditions.textToBe(
                By.cssSelector(".attack-text"),
                "Ataque seu oponente!"));

        By target = By.cssSelector(
                ".ng-star-inserted:nth-child(1) > .null:nth-child(1) > .intersection");

        wait.until(ExpectedConditions.elementToBeClickable(target))
                .click();

        wait.until(ExpectedConditions.textToBe(
                By.cssSelector(".attack-text"),
                "Ataque seu oponente!"));

        assertEquals("Ataque seu oponente!",
                driver.findElement(By.cssSelector(".attack-text")).getText());
    }
}