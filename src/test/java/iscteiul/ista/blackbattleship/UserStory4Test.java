package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 4:
 * Abri um jogo com um adversário aleatório.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4Page;

    /**
     * Configura o WebDriver (Chrome), define a dimensão da janela
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(844, 733));
        userStory4Page = new UserStory4(driver);
    }

    /**
     * Testa o início de uma partida online contra um adversário aleatório.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testJogarOnlineAdversarioAleatorio() throws InterruptedException {
        // 1. Abrir a página principal do jogo
        userStory4Page.openPage();
        Thread.sleep(1000);

        // 2. Aceitar cookies se o modal aparecer
        userStory4Page.acceptCookiesIfPresent();

        // 3. Clicar no botão "Play online"
        userStory4Page.clickPlayOnline();
        Thread.sleep(1000);

        // 4. Introduzir o nickname caso seja solicitado e confirmar
        userStory4Page.enterNicknameIfPrompted("Parlibisio");
        Thread.sleep(1500);

        // 5. Validar que entrou no matchmaking / partida online
        assertTrue(userStory4Page.isOnlineMatchmakingStarted(),
                "Deveria ter iniciado a procura de adversário ou entrado numa partida online.");
    }

    /**
     * Encerra a sessão do browser após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}