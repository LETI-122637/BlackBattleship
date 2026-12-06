
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class GameNavigationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstGame =
            By.cssSelector(".game-item:nth-child(1) .img-fluid");

    private final By chessLink = By.linkText("Xadrez");
    private final By battleshipLink = By.linkText("Batalha Naval");
    private final By gameTitle = By.cssSelector(".h3");

    public GameNavigationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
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
    }

    public void openFirstGame() {
        wait.until(ExpectedConditions.elementToBeClickable(firstGame))
                .click();
    }

    public void openChess() {
        wait.until(ExpectedConditions.elementToBeClickable(chessLink))
                .click();
    }

    public void openBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipLink))
                .click();
    }

    public String getGameTitle(String expectedTitle) {
        wait.until(ExpectedConditions.textToBe(gameTitle, expectedTitle));
        return driver.findElement(gameTitle).getText();
    }
}
