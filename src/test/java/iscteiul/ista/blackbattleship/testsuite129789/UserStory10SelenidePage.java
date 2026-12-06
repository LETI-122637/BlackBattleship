package iscteiul.ista.blackbattleship.testsuite129789;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide correspondente a US10 - Consultar Historico de Partidas.
 */
public class UserStory10SelenidePage {

    /**
     * Cabecalho principal da pagina de historico de partidas.
     */
    @FindBy(css = ".mb-0, h1")
    private SelenideElement historyHeading;

    /**
     * Selecionar o Historico no menu ou navegar diretamente para a pagina de historico.
     */
    public void openHistory() {
        SelenideElement historyLink = $("a[href*='match-history']");
        if (historyLink.exists() && historyLink.isDisplayed()) {
            historyLink.click();
        } else {
            open("https://papergames.io/pt-br/match-history");
        }
    }

    /**
     * Retorna o elemento do cabecalho da pagina de historico para validacao em Selenide.
     *
     * @return elemento Selenide correspondente ao cabecalho
     */
    public SelenideElement getHistoryHeading() {
        return historyHeading;
    }
}