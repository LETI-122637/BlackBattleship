
package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class EmojiShopSelenidePage {

    private final SelenideElement consentButton =
            $x("//button[normalize-space()='Consent']");

    private final SelenideElement shopLink =
            $(By.linkText("Loja"));

    private final SelenideElement emojiShop =
            $(".box-shadow-1:nth-child(3) .w-75");

    private final SelenideElement breadcrumb =
            $(".xng-breadcrumb-trail");

    public void open() {
        com.codeborne.selenide.Selenide.open(
                "https://papergames.io/pt-br/");
    }

    public void acceptConsent() {
        if (consentButton.isDisplayed()) {
            consentButton.click();
        }
    }

    public void openShop() {
        shopLink.shouldBe(visible, enabled).click();
    }

    public void openEmojiShop() {
        emojiShop.shouldBe(visible, enabled).click();
    }

    public String getBreadcrumbText() {
        return breadcrumb.shouldHave(exactText("Emojis"))
                .getText();
    }
}
