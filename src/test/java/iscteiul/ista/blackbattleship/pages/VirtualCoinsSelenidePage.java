
package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class VirtualCoinsSelenidePage {

    private final SelenideElement consentButton =
            $x("//button[normalize-space()='Consent']");

    private final SelenideElement shopLink =
            $(By.linkText("Loja"));

    private final SelenideElement virtualCoins =
            $(".box-shadow-1:nth-child(1) h3");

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

    public void openVirtualCoins() {
        virtualCoins.shouldBe(visible, enabled).click();
    }

    public String getBreadcrumbText() {
        return breadcrumb.shouldHave(exactText("Moedas"))
                .getText();
    }
}
