package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AttackOpponentSelenidePage {

    @FindBy(xpath = "//button[normalize-space()='Consent']")
    private SelenideElement consentButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGame;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement robotButton;

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    @FindBy(css = ".attack-text")
    private SelenideElement attackText;

    @FindBy(css = ".ng-star-inserted:nth-child(1) > .null:nth-child(1) > .intersection")
    private SelenideElement target;

    public void open() {
        com.codeborne.selenide.Selenide.open(
                "https://papergames.io/pt-br/");
    }

    public void acceptConsent() {
        if (consentButton.is(visible, Duration.ofSeconds(5))) {
            consentButton.shouldBe(enabled).click();
        }
    }

    public void openBattleship() {
        battleshipGame.shouldBe(visible, enabled).click();
    }

    public void playAgainstRobot() {
        robotButton.shouldBe(visible, enabled).click();
    }

    public void enterNickname(String nickname) {
        if (nicknameInput.is(visible, Duration.ofSeconds(5))) {
            nicknameInput.setValue(nickname);
            continueButton.shouldBe(visible, enabled).click();
        }
    }

    public void waitForAttack() {
        attackText.shouldHave(
                exactText("Ataque seu oponente!"),
                Duration.ofSeconds(20));
    }

    public void attackOpponent() {
        target.shouldBe(visible, enabled).click();
    }

    public String getAttackText() {
        waitForAttack();
        return attackText.getText();
    }
}