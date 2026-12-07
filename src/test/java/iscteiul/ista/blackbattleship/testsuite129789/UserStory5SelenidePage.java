package iscteiul.ista.blackbattleship.testsuite129789;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object em Selenide correspondente a US5 - Consultar Regras e Guias da Batalha Naval.
 */
public class UserStory5SelenidePage {

    /**
     * Cartao do jogo Batalha Naval na pagina inicial do Papergames.
     */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGameCard;

    /**
     * Cabecalho da seccao "Regras da Batalha Naval".
     */
    @FindBy(css = ".cms-content > h2:nth-child(2)")
    private SelenideElement rulesHeading;

    /**
     * Selecionar o jogo Batalha Naval na pagina inicial.
     */
    public void selectBattleshipGame() {
        battleshipGameCard.shouldBe(visible).click();
    }

    /**
     * Fazer scroll ate a seccao das regras da Batalha Naval.
     */
    public void scrollToRulesSection() {
        rulesHeading.shouldBe(visible).scrollIntoView("{block: 'center'}");
    }

    /**
     * Retorna o elemento do cabecalho das regras para validacao em Selenide.
     *
     * @return elemento Selenide correspondente ao titulo das regras
     */
    public SelenideElement getRulesHeading() {
        return rulesHeading;
    }
}