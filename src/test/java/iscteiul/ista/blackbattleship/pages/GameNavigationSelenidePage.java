
package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class GameNavigationSelenidePage {

    private final SelenideElement firstGame =
            $(".game-item:nth-child(1) .img-fluid");

    private final SelenideElement chessLink =
            $(By.linkText("Xadrez"));

    private final SelenideElement battleshipLink =
            $(By.linkText("Batalha Naval"));

    private final SelenideElement gameTitle = $(".h3");

    public void open() {
        com.codeborne.selenide.Selenide.open(
                "https://papergames.io/pt-br/");

        SelenideElement consentButton =
                $x("//button[normalize-space()='Consent']");

        if (consentButton.isDisplayed()) {
            consentButton.click();
        }
    }

    public void openFirstGame() {
        firstGame.shouldBe(visible, enabled).click();
    }

    public void openChess() {
        chessLink.shouldBe(visible, enabled).click();
    }

    public void openBattleship() {
        battleshipLink.shouldBe(visible, enabled).click();
    }

    public String getGameTitle(String expectedTitle) {
        return gameTitle
                .shouldHave(exactText(expectedTitle),
                        Duration.ofSeconds(15))
                .getText();
    }
}
