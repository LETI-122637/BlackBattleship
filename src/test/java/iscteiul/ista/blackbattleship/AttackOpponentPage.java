package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class AttackOpponentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton =
            By.xpath("//button[normalize-space()='Consent']");

    private final By battleshipGame =
            By.cssSelector(".game-item:nth-child(1) .img-fluid");

    private final By robotButton =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final By nicknameInput =
            By.cssSelector(".input-xl");

    private final By continueButton =
            By.cssSelector(".p-3 > .btn");

    private final By attackText =
            By.cssSelector(".attack-text");

    private final By target =
            By.cssSelector(".ng-star-inserted:nth-child(1) > .null:nth-child(1) > .intersection");

    public AttackOpponentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get("https://papergames.io/pt-br/");
    }

    public void acceptConsent() {
        try {
            WebDriverWait consentWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            consentWait.until(ExpectedConditions
                    .elementToBeClickable(consentButton)).click();

        } catch (TimeoutException e) {
            // Consentimento não apresentado
        }
    }

    public void openBattleship() {
        wait.until(ExpectedConditions
                .elementToBeClickable(battleshipGame)).click();
    }

    public void playAgainstRobot() {
        wait.until(ExpectedConditions
                .elementToBeClickable(robotButton)).click();
    }

    public void enterNickname(String nickname) {
        try {
            WebDriverWait nicknameWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            nicknameWait.until(ExpectedConditions
                            .visibilityOfElementLocated(nicknameInput))
                    .sendKeys(nickname);

            nicknameWait.until(ExpectedConditions
                    .elementToBeClickable(continueButton)).click();

        } catch (TimeoutException e) {
            // Nickname já definido
        }
    }

    public void waitForAttack() {
        wait.until(ExpectedConditions
                .textToBe(attackText, "Ataque seu oponente!"));
    }

    public void attackOpponent() {
        wait.until(ExpectedConditions
                .elementToBeClickable(target)).click();
    }

    public String getAttackText() {
        waitForAttack();
        return driver.findElement(attackText).getText();
    }
}