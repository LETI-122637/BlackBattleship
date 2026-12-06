package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes automatizados para a US8 - Criar um Torneio.
 */
public class UserStory8PageTest {

    private WebDriver driver;
    private UserStory8Page userStory8Page;

    /**
     * Aceder a pagina inicial do Papergames e definir tamanho da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1523, 693));
        driver.get("https://papergames.io/pt-br/");
        userStory8Page = new UserStory8Page(driver);
    }

    /**
     * Encerra a instancia do navegador apos a execucao de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Selecionar o jogo Batalha Naval, clicar no botao para criar torneio
     * e verificar que o titulo "Criação do torneio" esta visivel.
     */
    @Test
    @DisplayName("US8 - Criar um Torneio")
    public void testNavigateToCreateTournament() {
        userStory8Page.selectBattleshipGame();
        userStory8Page.clickCreateTournamentButton();
        assertEquals("Criação do torneio", userStory8Page.getCreateTournamentHeadingText());
    }
}