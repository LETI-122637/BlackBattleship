package iscteiul.ista.blackbattleship.testsuite129789;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide correspondente a US11 - Consultar Loja de Avatares (Monstros).
 */
public class UserStory11SelenidePage {

    /**
     * Cartao da categoria Monstros na loja.
     */
    @FindBy(css = ".box-shadow-1:nth-child(2) .w-75, img[alt='Monstros']")
    private SelenideElement monstersCategoryCard;

    /**
     * Breadcrumb com o titulo da categoria selecionada.
     */
    @FindBy(css = ".xng-breadcrumb-trail")
    private SelenideElement breadcrumbTrail;

    /**
     * Aceder a Loja de avatares no Papergames.
     */
    public void openShop() {
        SelenideElement shopLink = $("a[href*='/shop']");
        if (shopLink.exists() && shopLink.isDisplayed()) {
            shopLink.click();
        } else {
            open("https://papergames.io/pt-br/shop");
        }
    }

    /**
     * Selecionar a categoria Monstros na loja.
     */
    public void selectMonstersCategory() {
        monstersCategoryCard.shouldBe(visible).click();
    }

    /**
     * Retorna o elemento do breadcrumb da categoria para validacao em Selenide.
     *
     * @return elemento Selenide correspondente ao breadcrumb
     */
    public SelenideElement getCategoryBreadcrumb() {
        return breadcrumbTrail;
    }
}