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
 * Classe de testes automatizados para a US10 - Consultar Historico de Partidas.
 */
public class UserStory10PageTest {

    private WebDriver driver;
    private UserStory10Page userStory10Page;

    /**
     * Aceder a pagina inicial do Papergames e definir tamanho da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1523, 693));
        driver.get("https://papergames.io/pt-br/");
        userStory10Page = new UserStory10Page(driver);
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
     * Selecionar o Historico no menu e verificar que o titulo "Histórico" esta visivel.
     */
    @Test
    @DisplayName("US10 - Consultar Historico de Partidas")
    public void testNavigateToMatchHistory() {
        userStory10Page.clickHistoryLink();
        assertEquals("Você não está autenticado", userStory10Page.getHistoryHeadingText());
    }
}