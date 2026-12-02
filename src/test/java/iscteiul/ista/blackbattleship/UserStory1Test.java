package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 1:
 * Abri a página principal do jogo, introduzi o nickname e confirmei-o.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1Page;

    /**
     * Configura o WebDriver (Chrome), define a dimensão da janela
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(844, 692));
        userStory1Page = new UserStory1(driver);
    }

    /**
     * Testa a definição e confirmação de um nickname na página principal do jogo.
     *
     * @throws InterruptedException Caso a pausa de visualização seja interrompida.
     */
    @Test
    public void testDefinirNickname() throws InterruptedException {
        String expectedNickname = "Parlibisio";

        // 1. Abrir a página principal do jogo
        userStory1Page.openPage();
        Thread.sleep(1000);

        // 2. Aceitar cookies se o modal aparecer
        userStory1Page.acceptCookiesIfPresent();

        // 3. Clicar no botão inicial para abrir o diálogo de nickname
        userStory1Page.clickStartButton();
        Thread.sleep(1000);

        // 4. Introduzir o nickname e confirmar
        userStory1Page.enterAndConfirmNickname(expectedNickname);
        Thread.sleep(1500);

        // 5. Validar que o modal fechou e o nickname foi confirmado
        assertTrue(userStory1Page.isNicknameConfirmed(expectedNickname),
                "O modal de nickname deveria ter fechado após confirmar o nome '" + expectedNickname + "'.");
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