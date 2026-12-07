package iscteiul.ista.blackbattleship.testsuite129789;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object em Selenide correspondente a US8 - Criar um Torneio.
 */
public class UserStory8SelenidePage {

    /**
     * Cartao do jogo Batalha Naval na pagina inicial do Papergames.
     */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGameCard;

    /**
     * Botao para aceder a criacao de torneio.
     */
    @FindBy(css = ".position-relative > .front")
    private SelenideElement createTournamentButton;

    /**
     * Titulo principal da pagina de criacao de torneio.
     */
    @FindBy(css = "h1")
    private SelenideElement createTournamentHeading;

    /**
     * Selecionar o jogo Batalha Naval na pagina inicial.
     */
    public void selectBattleshipGame() {
        battleshipGameCard.shouldBe(visible).click();
    }

    /**
     * Clicar no botao para criar torneio.
     */
    public void clickCreateTournamentButton() {
        createTournamentButton.shouldBe(visible).click();
    }

    /**
     * Retorna o elemento do titulo da criacao de torneio para validacao em Selenide.
     *
     * @return elemento Selenide correspondente ao titulo
     */
    public SelenideElement getCreateTournamentHeading() {
        return createTournamentHeading;
    }
}