package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 1 (Definir Nickname)
 * na aplicação web Papergames.io (Battleship).
 * Encapsula os localizadores e as interações com os elementos da página.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores dos elementos da página
    private final By consentButton = By.cssSelector(".fc-cta-consent");
    private final By startPlayButton = By.cssSelector(".w-100:nth-child(1) .flex-grow-1");
    private final By nicknameInput = By.cssSelector(".input-xl");

    /**
     * Construtor da classe Page Object UserStory1.
     *
     * @param driver Instância do WebDriver utilizada para controlar o browser.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo Batalha Naval no Papergames.io.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o aviso de consentimento de cookies, caso este seja apresentado.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebElement consentBtn = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(consentButton));
            consentBtn.click();
        } catch (Exception ignored) {
            // O banner de cookies não apareceu ou já foi aceite
        }
    }

    /**
     * Clica no botão inicial para abrir o diálogo de registo de nickname.
     */
    public void clickStartButton() {
        WebElement startBtn = wait.until(ExpectedConditions.elementToBeClickable(startPlayButton));
        startBtn.click();
    }

    /**
     * Introduz o nickname pretendido no campo de texto e confirma com a tecla Enter.
     *
     * @param nickname Nome de jogador (nickname) a definir.
     */
    public void enterAndConfirmNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.clear();
        input.sendKeys(nickname);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Verifica se o modal de registo de nickname foi fechado com sucesso
     * após a submissão, confirmando que o utilizador avançou para o lobby.
     *
     * @param nickname Nome de jogador esperado.
     * @return true se o diálogo de input desapareceu; false caso contrário.
     */
    public boolean isNicknameConfirmed(String nickname) {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(nicknameInput));
        } catch (Exception e) {
            return false;
        }
    }
}