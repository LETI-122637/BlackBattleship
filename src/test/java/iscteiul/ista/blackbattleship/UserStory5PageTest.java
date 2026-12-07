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
 * Classe de testes automatizados para a US5 - Consultar Regras e Guias do Jogo.
 */
public class UserStory5PageTest {

    private WebDriver driver;
    private UserStory5Page userStory5Page;

    /**
     * Aceder a pagina inicial do Papergames e definir tamanho da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        driver.get("https://papergames.io/pt-br/");
        userStory5Page = new UserStory5Page(driver);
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
     * Selecionar o jogo Batalha Naval, fazer scroll ate a seccao das regras
     * e verificar que o titulo "Regras da Batalha Naval" esta visivel.
     */
    @Test
    @DisplayName("US5 - Consultar Regras e Guias do Jogo")
    public void testConsultBattleshipRules() {
        userStory5Page.selectBattleshipGame();
        userStory5Page.scrollToRulesSection();
        assertEquals("Regras da Batalha Naval", userStory5Page.getRulesHeadingText());
    }
}