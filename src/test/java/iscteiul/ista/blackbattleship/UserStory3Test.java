package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 3:
 * Cliquei em play with a friend, introduzi o nickname e entrei na página da sala privada.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3Page;

    /**
     * Configura o WebDriver (Chrome), define a dimensão da janela
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(844, 733));
        userStory3Page = new UserStory3(driver);
    }

    /**
     * Testa a entrada na página de jogo contra um amigo após inserir o nickname.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testEntrarSalaPrivadaComAmigo() throws InterruptedException {
        // 1. Abrir a página principal do jogo
        userStory3Page.openPage();
        Thread.sleep(1000);

        // 2. Aceitar cookies se o modal aparecer
        userStory3Page.acceptCookiesIfPresent();

        // 3. Clicar no botão "Play with a friend"
        userStory3Page.clickPlayWithFriend();
        Thread.sleep(1000);

        // 4. Introduzir o nickname e confirmar
        userStory3Page.enterNicknameIfPrompted("Parlibisio");
        Thread.sleep(1500);

        // 5. Validar que entrou na página da sala privada
        assertTrue(userStory3Page.isPrivateRoomEntered(),
                "Deveria ter entrado na página da sala privada após inserir o nickname.");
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