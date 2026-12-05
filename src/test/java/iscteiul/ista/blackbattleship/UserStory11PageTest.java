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
 * Classe de testes automatizados para a US11 - Consultar Loja de Avatares (Monstros).
 */
public class UserStory11PageTest {

    private WebDriver driver;
    private UserStory11Page userStory11Page;

    /**
     * Aceder a pagina inicial do Papergames e definir tamanho da janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1523, 693));
        driver.get("https://papergames.io/pt-br/");
        userStory11Page = new UserStory11Page(driver);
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
     * Aceder a Loja, selecionar a categoria Monstros e verificar que o titulo "Monstros" esta visivel.
     */
    @Test
    @DisplayName("US11 - Consultar Loja de Avatares (Monstros)")
    public void testNavigateToMonstersShop() {
        userStory11Page.openShop();
        userStory11Page.selectMonstersCategory();
        assertEquals("Monstros", userStory11Page.getCategoryBreadcrumbText());
    }
}