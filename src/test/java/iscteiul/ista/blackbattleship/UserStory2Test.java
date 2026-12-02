package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 2:
 * Entrei numa partida com um robot.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2Page;

    /**
     * Configura o WebDriver (Chrome), define a dimensão da janela
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(844, 733));
        userStory2Page = new UserStory2(driver);
    }

    /**
     * Testa o início de uma partida de Batalha Naval contra um adversário robot.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testJogarContraRobot() throws InterruptedException {
        // 1. Abrir a página principal do jogo
        userStory2Page.openPage();
        Thread.sleep(1000);

        // 2. Aceitar cookies se o modal aparecer
        userStory2Page.acceptCookiesIfPresent();

        // 3. Clicar no botão "Play vs robot"
        userStory2Page.clickPlayVsRobot();
        Thread.sleep(1000);

        // 4. Definir nickname caso seja solicitado pelo diálogo
        userStory2Page.enterNicknameIfPrompted("Parlibisio");
        Thread.sleep(2000);

        // 5. Validar que a partida contra o robot começou
        assertTrue(userStory2Page.isMatchStarted(),
                "A partida contra o robot deveria ter sido iniciada.");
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